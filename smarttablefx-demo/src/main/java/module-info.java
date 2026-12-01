module com.smarttablefx.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.smarttablefx.core;


    opens com.smarttablefx.demo to javafx.fxml;
    exports com.smarttablefx.demo;
}