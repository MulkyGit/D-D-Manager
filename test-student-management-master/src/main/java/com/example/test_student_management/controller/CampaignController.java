package com.example.test_student_management.controller;

import com.example.test_student_management.model.Campaign;
import com.example.test_student_management.model.Npc;
import com.example.test_student_management.repository.CampaignRepository;
import com.example.test_student_management.repository.NpcRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Region;

import java.sql.SQLException;

public class CampaignController {
    private static final int PAGE_SIZE = 10;

    @FXML private TextField idField;
    @FXML private ComboBox<Campaign> campaignComboBox;
    @FXML private TextField nameField;
    @FXML private TextField affiliationField;
    @FXML private TextArea backstoryArea;
    @FXML private TableView<Npc> npcTable;
    @FXML private TableColumn<Npc, Integer> idColumn;
    @FXML private TableColumn<Npc, Integer> campaignColumn;
    @FXML private TableColumn<Npc, String> nameColumn;
    @FXML private TableColumn<Npc, String> affiliationColumn;
    @FXML private TableColumn<Npc, String> backstoryColumn;
    @FXML private Pagination npcPagination;

    private final NpcRepository npcRepository = new NpcRepository();
    private final CampaignRepository campaignRepository = new CampaignRepository();
    private final ObservableList<Npc> npcs = FXCollections.observableArrayList();
    private final ObservableList<Campaign> campaigns = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        campaignColumn.setCellValueFactory(new PropertyValueFactory<>("campaignId"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        affiliationColumn.setCellValueFactory(new PropertyValueFactory<>("affiliation"));
        backstoryColumn.setCellValueFactory(new PropertyValueFactory<>("backstory"));

        npcTable.setItems(npcs);
        campaignComboBox.setItems(campaigns);

        npcTable.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, selected) -> populateForm(selected));
        npcPagination.setPageFactory(this::createPage);
        npcPagination.currentPageIndexProperty().addListener((obs, oldIndex, newIndex) -> {
            try {
                loadPage(newIndex.intValue());
            } catch (SQLException e) {
                showError("Database error", e.getMessage());
            }
        });
        loadCampaigns();
        refreshPagination();
    }

    @FXML
    private void handleAdd(ActionEvent event) {
        if (!validateForm(true)) return;
        try {
            npcRepository.insert(buildNpc(false));
            clearForm();
            refreshPagination();
        } catch (Exception e) {
            showError("Unable to add NPC", e.getMessage());
        }
    }

    @FXML
    private void handleUpdate(ActionEvent event) {
        if (!validateForm(false)) return;
        try {
            npcRepository.update(buildNpc(true));
            clearForm();
            refreshPagination();
        } catch (Exception e) {
            showError("Unable to update NPC", e.getMessage());
        }
    }

    @FXML
    private void handleDelete(ActionEvent event) {
        Npc selected = npcTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("No selection", "Choose an NPC to delete.");
            return;
        }
        try {
            npcRepository.delete(selected.getId());
            clearForm();
            refreshPagination();
        } catch (Exception e) {
            showError("Unable to delete NPC", e.getMessage());
        }
    }

    @FXML
    private void handleClear(ActionEvent event) {
        clearForm();
    }

    private void refreshPagination() {
        try {
            int totalNpcs = npcRepository.countAll();
            int pageCount = Math.max(1, (int) Math.ceil(totalNpcs / (double) PAGE_SIZE));
            npcPagination.setPageCount(pageCount);
            int pageIndex = Math.min(npcPagination.getCurrentPageIndex(), pageCount - 1);
            npcPagination.setCurrentPageIndex(pageIndex);
            loadPage(pageIndex);
        } catch (SQLException e) {
            showError("Database error", e.getMessage());
        }
    }

    private javafx.scene.Node createPage(int pageIndex) { return new Region(); }

    private void loadPage(int pageIndex) throws SQLException {
        int offset = pageIndex * PAGE_SIZE;
        npcs.setAll(npcRepository.findPage(PAGE_SIZE, offset));
        npcTable.getSelectionModel().clearSelection();
    }

    private Npc buildNpc(boolean includeId) {
        Npc npc = new Npc();
        if (includeId) npc.setId(Integer.parseInt(idField.getText().trim()));
        npc.setCampaignId(campaignComboBox.getValue().getId());
        npc.setName(nameField.getText().trim());
        npc.setAffiliation(affiliationField.getText().trim());
        npc.setBackstory(backstoryArea.getText().trim());
        return npc;
    }

    private boolean validateForm(boolean allowEmptyId) {
        if (!allowEmptyId && idField.getText().trim().isEmpty()) {
            showError("Missing selection", "Select an NPC from the table first.");
            return false;
        }
        if (nameField.getText().trim().isEmpty() || campaignComboBox.getValue() == null) {
            showError("Missing data", "NPC Name and Campaign are required.");
            return false;
        }
        return true;
    }

    private void populateForm(Npc npc) {
        if (npc == null) return;
        idField.setText(String.valueOf(npc.getId()));
        nameField.setText(npc.getName());
        affiliationField.setText(npc.getAffiliation());
        backstoryArea.setText(npc.getBackstory());
        campaignComboBox.getItems().stream()
                .filter(c -> c.getId() == npc.getCampaignId())
                .findFirst()
                .ifPresent(campaignComboBox::setValue);
    }

    private void clearForm() {
        idField.clear();
        nameField.clear();
        affiliationField.clear();
        backstoryArea.clear();
        campaignComboBox.setValue(null);
        npcTable.getSelectionModel().clearSelection();
    }

    private void loadCampaigns() {
        try {
            campaigns.setAll(campaignRepository.findAll());
        } catch (SQLException e) {
            showError("Database error", e.getMessage());
        }
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message, ButtonType.OK);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}