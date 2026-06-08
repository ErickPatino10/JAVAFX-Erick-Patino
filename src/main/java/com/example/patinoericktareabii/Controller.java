package com.example.patinoericktareabii;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class Controller {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtEdad;

    @FXML
    private ComboBox<String> cmbCarrera;

    @FXML
    private ComboBox<String> cmbSemestre;

    @FXML
    private ListView<String> lstMaterias;

    @FXML
    private TextField txtNumero1;

    @FXML
    private TextField txtNumero2;

    @FXML
    private ComboBox<String> cmbOperacion;

    @FXML
    private TextField txtResultado;

    @FXML
    private ListView<String> lstHistorial;

    private ObservableList<String> historial =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        cmbCarrera.setItems(
                FXCollections.observableArrayList(
                        "Desarrollo de Software",
                        "Electromecánica",
                        "Redes y Telecomunicaciones"
                )
        );

        cmbSemestre.setItems(
                FXCollections.observableArrayList(
                        "1er Semestre",
                        "2do Semestre",
                        "3er Semestre",
                        "4to Semestre",
                        "5to Semestre"
                )
        );

        lstMaterias.setItems(
                FXCollections.observableArrayList(
                        "Programación",
                        "Base de Datos",
                        "Ingeniería de Software",
                        "Circuitos Eléctricos",
                        "Máquinas Eléctricas",
                        "Automatización Industrial",
                        "Redes",
                        "Telecomunicaciones",
                        "Seguridad Informática"
                )
        );

        cmbOperacion.setItems(
                FXCollections.observableArrayList(
                        "Suma",
                        "Resta",
                        "Multiplicación",
                        "División",
                        "Potencia",
                        "Raíz Cuadrada",
                        "Promedio"
                )
        );

        lstHistorial.setItems(historial);
    }

    @FXML
    private void registrarEncuesta() {

        String nombre = txtNombre.getText();
        String edad = txtEdad.getText();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Encuesta");
        alert.setHeaderText("Datos Registrados");

        alert.setContentText(
                "Nombre: " + nombre +
                        "\nEdad: " + edad +
                        "\nCarrera: " + cmbCarrera.getValue() +
                        "\nSemestre: " + cmbSemestre.getValue()
        );

        alert.showAndWait();
    }

    @FXML
    private void calcular() {

        try {

            double n1 =
                    Double.parseDouble(txtNumero1.getText());

            double resultado = 0;

            String op = cmbOperacion.getValue();

            switch (op) {

                case "Suma":
                    resultado = n1 +
                            Double.parseDouble(txtNumero2.getText());
                    break;

                case "Resta":
                    resultado = n1 -
                            Double.parseDouble(txtNumero2.getText());
                    break;

                case "Multiplicación":
                    resultado = n1 *
                            Double.parseDouble(txtNumero2.getText());
                    break;

                case "División":

                    double n2 =
                            Double.parseDouble(txtNumero2.getText());

                    if (n2 == 0) {
                        mostrarError("No se puede dividir para cero");
                        return;
                    }

                    resultado = n1 / n2;
                    break;

                case "Potencia":
                    resultado = Math.pow(
                            n1,
                            Double.parseDouble(txtNumero2.getText())
                    );
                    break;

                case "Raíz Cuadrada":

                    if (n1 < 0) {
                        mostrarError("Número inválido");
                        return;
                    }

                    resultado = Math.sqrt(n1);
                    break;

                case "Promedio":
                    resultado =
                            (n1 +
                                    Double.parseDouble(txtNumero2.getText()))
                                    / 2.0;
                    break;
            }

            txtResultado.setText(
                    String.format("%.2f", resultado)
            );

        } catch (Exception e) {

            mostrarError("Ingrese números válidos");
        }
    }

    @FXML
    private void agregarHistorial() {

        if (!txtResultado.getText().isEmpty()) {

            historial.add(
                    cmbOperacion.getValue()
                            + " = "
                            + txtResultado.getText()
            );
        }
    }

    @FXML
    private void borrarHistorial() {

        historial.clear();
    }

    @FXML
    private void limpiarEncuesta() {

        txtNombre.clear();
        txtEdad.clear();

        cmbCarrera.setValue(null);
        cmbSemestre.setValue(null);

        lstMaterias.getSelectionModel().clearSelection();
    }

    @FXML
    private void limpiarCalculo() {

        txtNumero1.clear();
        txtNumero2.clear();
        txtResultado.clear();

        cmbOperacion.setValue(null);
    }

    private void mostrarError(String mensaje) {

        Alert alert =
                new Alert(Alert.AlertType.ERROR);

        alert.setContentText(mensaje);

        alert.showAndWait();
    }
}