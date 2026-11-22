package org.preparacion.F5_CC;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.design.*;
import net.sf.jasperreports.view.JasperViewer;
import javafx.application.Platform;


import java.util.ArrayList;
import java.util.List;


public class F5_CC {
    private final List<Tarea> tareas = new ArrayList<>();
    private ListView<Tarea> lista;
    private Stage ventana;

    public void start(Stage stage) {
        ventana = stage;
        login();
    }


    private void login() {
        TextField usuario = new TextField();
        PasswordField password = new PasswordField();
        Button entrar = new Button("Entrar");

        VBox panel = new VBox(10, new Label("Acceso"), new Label("Usuario:"), usuario,
                new Label("Contraseña:"), password, entrar);
        panel.setPadding(new Insets(20));

        entrar.setOnAction(e -> {
            if (usuario.getText().isBlank() || password.getText().isBlank()) {
                aviso("Introduce usuario y contraseña", "Error al validar campos");
            } else principal();
        });

        ventana.setScene(new Scene(panel, 300, 250));
        ventana.setTitle("Gestor de tareas");
        ventana.show();
    }


    private void principal() {
        lista = new ListView<>(FXCollections.observableArrayList(tareas));
        lista.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Tarea tarea, boolean vacio) {
                super.updateItem(tarea, vacio);
                setText(vacio ? null : tarea.getNombre() + " - " + tarea.getPorcentaje() + "% - " + tarea.getEstado());
            }
        });

        Button crear = new Button("Crear tarea");
        Button modificar = new Button("Modificar tarea");
        Button estadisticas = new Button("Estadísticas");
        Button informe = new Button("Generar informe");

        crear.setOnAction(e -> formulario(null));
        modificar.setOnAction(e -> {
            if (lista.getSelectionModel().getSelectedItem() != null)
                formulario(lista.getSelectionModel().getSelectedItem());
            else aviso("Selecciona una tarea", "Error al modificar tarea");
        });
        estadisticas.setOnAction(e -> mostrarEstadisticas());
        informe.setOnAction(e -> generarInforme());

        VBox panel = new VBox(10, new Label("Tareas"), lista, crear, modificar, estadisticas, informe);
        panel.setPadding(new Insets(15));
        ventana.setScene(new Scene(panel, 500, 500));
    }


    private void formulario(Tarea tarea) {
        boolean nueva = tarea == null;
        if (nueva) tarea = new Tarea("", "", 0, "", "");

        TextField nombre = new TextField(tarea.getNombre());
        TextField descripcion = new TextField(tarea.getDescripcion());
        TextField porcentaje = new TextField(String.valueOf(tarea.getPorcentaje()));
        TextField responsable = new TextField(tarea.getResponsable());
        TextField ubicacion = new TextField(tarea.getUbicacion());

        Dialog<ButtonType> dialogo = new Dialog<>();
        dialogo.setTitle(nueva ? "Crear tarea" : "Modificar tarea");
        dialogo.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        GridPane panel = new GridPane();
        panel.setHgap(10);
        panel.setVgap(10);
        panel.setPadding(new Insets(10));
        panel.addRow(0, new Label("Nombre:"), nombre);
        panel.addRow(1, new Label("Descripción:"), descripcion);
        panel.addRow(2, new Label("Porcentaje:"), porcentaje);
        panel.addRow(3, new Label("Responsable:"), responsable);
        panel.addRow(4, new Label("Ubicación:"), ubicacion);
        dialogo.getDialogPane().setContent(panel);

        Tarea finalTarea = tarea;
        dialogo.showAndWait().ifPresent(boton -> {
            if (boton == ButtonType.OK) {
                try {
                    int p = Integer.parseInt(porcentaje.getText());
                    if (nombre.getText().isBlank() || responsable.getText().isBlank() || p < 0 || p > 100) {
                        aviso("Revisa los datos introducidos", "Error al validar campos");
                        return;
                    }
                    finalTarea.setNombre(nombre.getText());
                    finalTarea.setDescripcion(descripcion.getText());
                    finalTarea.setPorcentaje(p);
                    finalTarea.setResponsable(responsable.getText());
                    finalTarea.setUbicacion(ubicacion.getText());
                    if (nueva) tareas.add(finalTarea);
                    lista.setItems(FXCollections.observableArrayList(tareas));
                } catch (NumberFormatException ex) {
                    aviso("El porcentaje debe ser un número",  "Error creando tarea");
                }
            }
        });
    }


    private void mostrarEstadisticas() {
        int iniciadas = 0, curso = 0, finalizadas = 0;
        for (Tarea t : tareas) {
            if (t.getPorcentaje() == 0) iniciadas++;
            else if (t.getPorcentaje() == 100) finalizadas++;
            else curso++;
        }
        aviso("Total: " + tareas.size() + "\nIniciadas: " + iniciadas +
                "\nEn curso: " + curso + "\nFinalizadas: " + finalizadas, "Estadisticas");
    }


    private void generarInforme() {
        try {
            JasperDesign disenio = new JasperDesign();
            disenio.setName("InformeTareas");
            disenio.setPageWidth(595);
            disenio.setPageHeight(842);
            disenio.setColumnWidth(515);
            disenio.setLeftMargin(40);
            disenio.setRightMargin(40);
            disenio.setTopMargin(30);
            disenio.setBottomMargin(30);

            JRDesignField nombre = new JRDesignField();
            nombre.setName("nombre");
            nombre.setValueClass(String.class);
            disenio.addField(nombre);
            JRDesignField responsable = new JRDesignField();
            responsable.setName("responsable");
            responsable.setValueClass(String.class);
            disenio.addField(responsable);
            JRDesignField porcentaje = new JRDesignField();
            porcentaje.setName("porcentaje");
            porcentaje.setValueClass(Integer.class);
            disenio.addField(porcentaje);
            JRDesignField estado = new JRDesignField();
            estado.setName("estado");
            estado.setValueClass(String.class);
            disenio.addField(estado);

            JRDesignBand titulo = new JRDesignBand();
            titulo.setHeight(40);
            JRDesignStaticText texto = new JRDesignStaticText();
            texto.setText("Informe de tareas");
            texto.setX(0); texto.setY(0); texto.setWidth(515); texto.setHeight(30);
            titulo.addElement(texto);
            disenio.setTitle(titulo);

            JRDesignBand detalle = new JRDesignBand();
            detalle.setHeight(25);
            String[] campos = {"nombre", "responsable", "porcentaje", "estado"};
            int x = 0;
            int[] anchos = {180, 130, 80, 125};
            for (int i = 0; i < campos.length; i++) {
                JRDesignTextField campo = new JRDesignTextField();
                campo.setX(x); campo.setY(0); campo.setWidth(anchos[i]); campo.setHeight(25);
                campo.setExpression(new JRDesignExpression("$F{" + campos[i] + "}"));
                detalle.addElement(campo);
                x += anchos[i];
            }
            ((JRDesignSection) disenio.getDetailSection()).addBand(detalle);


            JasperReport reporte = JasperCompileManager.compileReport(disenio);
            JasperPrint resultado = JasperFillManager.fillReport(reporte, null,
                    new JRBeanCollectionDataSource(tareas));
            JasperViewer viewer = new JasperViewer(resultado, false);
            viewer.setVisible(true);
        } catch (Exception e) {
            aviso("No se pudo generar el informe", "Error al generar el informe");
        }
    }


    private void aviso(String mensaje, String titulo) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION, mensaje);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }


    public static class Tarea {
        private String nombre, descripcion, responsable, ubicacion;
        private int porcentaje;


        public Tarea(String nombre, String descripcion, int porcentaje, String responsable, String ubicacion) {
            this.nombre = nombre;
            this.descripcion = descripcion;
            this.porcentaje = porcentaje;
            this.responsable = responsable;
            this.ubicacion = ubicacion;
        }

        public String getNombre() { return nombre; }
        public String getDescripcion() { return descripcion; }
        public int getPorcentaje() { return porcentaje; }
        public String getResponsable() { return responsable; }
        public String getUbicacion() { return ubicacion; }
        public String getEstado() {
            if (porcentaje == 0) return "Iniciada";
            if (porcentaje == 100) return "Finalizada";
            return "En curso";
        }

        public void setNombre(String nombre) { this.nombre = nombre; }
        public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
        public void setPorcentaje(int porcentaje) { this.porcentaje = porcentaje; }
        public void setResponsable(String responsable) { this.responsable = responsable; }
        public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    }

    public static void main(String[] args) {
        Platform.startup(() -> new F5_CC().start(new Stage()));
    }}
