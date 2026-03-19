module com.example.atividadenoite {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.atividadenoite to javafx.fxml;
    exports com.example.atividadenoite;

    opens com.example.atividadenoite.controller to javafx.fxml;
    exports com.example.atividadenoite.controller;
}