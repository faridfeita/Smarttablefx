package com.smarttablefx.demo;

import com.smarttablefx.core.SmartTable;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        stage.setScene(new Scene(new SmartTable(), 600, 400));
        stage.setTitle("SmartTableFX Demo");
        stage.show();
    }
}
