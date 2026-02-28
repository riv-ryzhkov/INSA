module com.example.dcdl {
    requires java.desktop;
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.dcdl to javafx.fxml;
    exports com.example.dcdl;
}