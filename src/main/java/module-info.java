module com.example.software {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.desktop;
    requires javafx.graphics;
    requires javafx.base;

    opens com.example.software to javafx.fxml;
    exports com.example.software;
}