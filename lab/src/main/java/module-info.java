module diatheca {
    requires javafx.controls;
    requires javafx.fxml;

    opens diatheca to javafx.fxml;
    exports diatheca;
}
