module com.example.patinoericktareabii {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.patinoericktareabii to javafx.fxml;
    exports com.example.patinoericktareabii;
}