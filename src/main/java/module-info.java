module org.example.aplicacionreservavideojuegos {
    requires javafx.controls;
    requires javafx.fxml;


    opens es.cifpcarlos3.aplicacionreservavideojuegos to javafx.fxml;
    exports es.cifpcarlos3.aplicacionreservavideojuegos;
    exports es.cifpcarlos3.aplicacionreservavideojuegos.Controllers;
    opens es.cifpcarlos3.aplicacionreservavideojuegos.Controllers to javafx.fxml;
}