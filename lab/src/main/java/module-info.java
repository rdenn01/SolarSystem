module diatheca {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens diatheca to javafx.fxml;
    exports diatheca;
}
