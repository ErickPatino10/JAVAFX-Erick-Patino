package com.example.patinoericktareabii;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AplicacionJavaFX extends Application {

    private TextField txtNombre;
    private TextField txtEdad;
    private ComboBox<String> cmbCarrera;
    private ListView<String> listaMaterias;
    private Label lblResultadoEncuesta;

    private TextField txtNumero1;
    private TextField txtNumero2;
    private TextField txtResultado;
    private ComboBox<String> cmbOperacion;
    private Label lblMensajeCalculo;

    @Override
    public void start(Stage stage) {

        BorderPane root = new BorderPane();

        root.setTop(crearCabecera());

        HBox centro = new HBox(20);
        centro.setPadding(new Insets(15));

        VBox panelEncuesta = crearPanelEncuesta();
        VBox panelCalculos = crearPanelCalculos();

        HBox.setHgrow(panelEncuesta, Priority.ALWAYS);
        HBox.setHgrow(panelCalculos, Priority.ALWAYS);

        centro.getChildren().addAll(panelEncuesta, panelCalculos);

        root.setCenter(centro);

        Scene scene = new Scene(root, 900, 600);

        stage.setTitle("Sistema de Encuesta y Calculadora");
        stage.setScene(scene);
        stage.show();
    }

    private VBox crearCabecera() {

        Label titulo = new Label("SISTEMA DE ENCUESTA Y CALCULADORA");

        titulo.setStyle(
                "-fx-font-size: 22px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;"
        );

        VBox cabecera = new VBox(titulo);
        cabecera.setAlignment(Pos.CENTER);
        cabecera.setPadding(new Insets(15));

        cabecera.setStyle("-fx-background-color: #1a1a2e;");

        return cabecera;
    }

    private VBox crearPanelEncuesta() {

        Label lblTitulo = new Label("ENCUESTA ESTUDIANTIL");

        Label lblNombre = new Label("Nombre:");
        txtNombre = new TextField();

        Label lblEdad = new Label("Edad:");
        txtEdad = new TextField();

        Label lblCarrera = new Label("Carrera:");

        cmbCarrera = new ComboBox<>(
                FXCollections.observableArrayList(
                        "Sistemas",
                        "Medicina",
                        "Derecho",
                        "Administración"
                )
        );

        Label lblMaterias = new Label("Materias Favoritas:");

        listaMaterias = new ListView<>(
                FXCollections.observableArrayList(
                        "Programación",
                        "Base de Datos",
                        "Redes",
                        "Matemáticas",
                        "Física"
                )
        );

        listaMaterias.setPrefHeight(120);

        Button btnRegistrar = new Button("Registrar");
        Button btnLimpiar = new Button("Limpiar");

        btnRegistrar.setOnAction(e -> registrarEncuesta());
        btnLimpiar.setOnAction(e -> limpiarEncuesta());

        lblResultadoEncuesta = new Label();

        VBox panel = new VBox(10,
                lblTitulo,
                lblNombre,
                txtNombre,
                lblEdad,
                txtEdad,
                lblCarrera,
                cmbCarrera,
                lblMaterias,
                listaMaterias,
                btnRegistrar,
                btnLimpiar,
                lblResultadoEncuesta
        );

        panel.setPadding(new Insets(15));

        panel.setStyle(
                "-fx-border-color: gray;" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 10;"
        );

        return panel;
    }

    private VBox crearPanelCalculos() {

        Label lblTitulo = new Label("CALCULADORA");

        Label lblNumero1 = new Label("Número 1:");
        txtNumero1 = new TextField();

        Label lblNumero2 = new Label("Número 2:");
        txtNumero2 = new TextField();

        Label lblOperacion = new Label("Operación:");

        cmbOperacion = new ComboBox<>(
                FXCollections.observableArrayList(
                        "Suma",
                        "Resta",
                        "Multiplicación",
                        "División",
                        "Potencia",
                        "Promedio"
                )
        );

        Label lblResultado = new Label("Resultado:");

        txtResultado = new TextField();
        txtResultado.setEditable(false);

        Button btnCalcular = new Button("Calcular");
        Button btnLimpiar = new Button("Limpiar");

        btnCalcular.setOnAction(e -> realizarCalculo());
        btnLimpiar.setOnAction(e -> limpiarCalculo());

        lblMensajeCalculo = new Label();

        VBox panel = new VBox(10,
                lblTitulo,
                lblNumero1,
                txtNumero1,
                lblNumero2,
                txtNumero2,
                lblOperacion,
                cmbOperacion,
                lblResultado,
                txtResultado,
                btnCalcular,
                btnLimpiar,
                lblMensajeCalculo
        );

        panel.setPadding(new Insets(15));

        panel.setStyle(
                "-fx-border-color: gray;" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 10;"
        );

        return panel;
    }

    private void registrarEncuesta() {

        String nombre = txtNombre.getText().trim();

        if(nombre.isEmpty()){
            lblResultadoEncuesta.setText("Ingrese el nombre.");
            return;
        }

        try {

            int edad = Integer.parseInt(txtEdad.getText().trim());

            String carrera = cmbCarrera.getValue();

            if(carrera == null){
                lblResultadoEncuesta.setText("Seleccione una carrera.");
                return;
            }

            lblResultadoEncuesta.setText(
                    "Nombre: " + nombre +
                            "\nEdad: " + edad +
                            "\nCarrera: " + carrera
            );

        } catch (NumberFormatException e) {

            lblResultadoEncuesta.setText("Edad inválida.");
        }
    }

    private void realizarCalculo() {

        try {

            double n1 = Double.parseDouble(txtNumero1.getText().trim());
            double n2 = Double.parseDouble(txtNumero2.getText().trim());

            String operacion = cmbOperacion.getValue();

            if(operacion == null){
                lblMensajeCalculo.setText("Seleccione una operación.");
                return;
            }

            double resultado = 0;

            switch (operacion) {

                case "Suma":
                    resultado = n1 + n2;
                    break;

                case "Resta":
                    resultado = n1 - n2;
                    break;

                case "Multiplicación":
                    resultado = n1 * n2;
                    break;

                case "División":

                    if(n2 == 0){
                        lblMensajeCalculo.setText("No se puede dividir para cero.");
                        return;
                    }

                    resultado = n1 / n2;
                    break;

                case "Potencia":
                    resultado = Math.pow(n1, n2);
                    break;

                case "Promedio":
                    resultado = (n1 + n2) / 2.0;
                    break;
            }

            txtResultado.setText(String.format("%.2f", resultado));
            lblMensajeCalculo.setText("Operación realizada.");

        } catch (NumberFormatException e) {

            lblMensajeCalculo.setText("Ingrese números válidos.");
        }
    }

    private void limpiarEncuesta() {

        txtNombre.clear();
        txtEdad.clear();
        cmbCarrera.setValue(null);

        listaMaterias.getSelectionModel().clearSelection();

        lblResultadoEncuesta.setText("");
    }

    private void limpiarCalculo() {

        txtNumero1.clear();
        txtNumero2.clear();
        txtResultado.clear();

        cmbOperacion.setValue(null);

        lblMensajeCalculo.setText("");
    }

    public static void main(String[] args) {
        launch(args);
    }
}