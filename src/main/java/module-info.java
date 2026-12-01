module com.smarttablefx.smarttablefx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.smarttablefx.smarttablefx to javafx.fxml;
    exports com.smarttablefx.smarttablefx;
}