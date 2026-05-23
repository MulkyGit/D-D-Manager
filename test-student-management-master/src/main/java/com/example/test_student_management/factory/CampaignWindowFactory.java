package com.example.test_student_management.factory;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import java.io.IOException;

public final class CampaignWindowFactory {
    private CampaignWindowFactory() {}

    public static Scene createScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(CampaignWindowFactory.class.getResource("/com/example/test_student_management/campaign-view.fxml"));
        return new Scene(loader.load());
    }
}