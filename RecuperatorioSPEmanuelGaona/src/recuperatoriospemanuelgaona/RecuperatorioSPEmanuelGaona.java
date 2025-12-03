package recuperatoriospemanuelgaona;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.time.LocalDate;
import java.io.IOException;

public class RecuperatorioSPEmanuelGaona extends Application {

    private GestorTienda gestor;
    private ListView<Producto> listaVisual;
    
    private TextField txtNombre, txtConcentracion, txtEspecial;
    private DatePicker dtpVencimiento;
    private ComboBox<String> cmbTipo;
    private Label lblMensaje;

    @Override
    public void start(Stage stage) throws Exception {

        gestor = new GestorTienda();
        
        //ENCABEZADO
        Label lblTitulo = new Label("Gestion de Limpieza");
        StackPane encabezado = new StackPane(lblTitulo);

        //LISTA DE PRODUCTOS
        listaVisual = new ListView<>();
        listaVisual.getItems().addAll(gestor.getListaProductos());
        
        //FORMULARIO
        Label lblTituloFormulario = new Label("Carga de Productos:");

        //FILA NOMBRE
        Label lblNombre = new Label("Nombre: ");
        txtNombre = new TextField();
        HBox filaNombre = new HBox(10, lblNombre, txtNombre);

        //FILA CONCENTRACION
        Label lblConc = new Label("Concentracion: ");
        txtConcentracion = new TextField();
        HBox filaConc = new HBox(10, lblConc, txtConcentracion);

        //FILA FECHA
        Label lblFecha = new Label("Vencimiento: ");
        dtpVencimiento = new DatePicker(); 
        dtpVencimiento.setEditable(false);
        HBox filaFecha = new HBox(10, lblFecha, dtpVencimiento);

        //FILA CAMPODINAMICO
        Label lblEspecial = new Label("Info Extra:");
        txtEspecial = new TextField();
        HBox filaEspecial = new HBox(10, lblEspecial, txtEspecial);

        filaEspecial.setVisible(false);
        filaEspecial.setManaged(false);

        
        //FILA TIPO PRODUCTO
        Label lblTipo = new Label("Tipo: ");
        cmbTipo = new ComboBox<>();
        cmbTipo.getItems().addAll("Quimico", "Ecologico");
        cmbTipo.setPromptText("Seleccione tipo...");

        cmbTipo.setOnAction(e -> {
            String seleccion = cmbTipo.getValue();
            if (seleccion != null) {
                filaEspecial.setVisible(true);
                filaEspecial.setManaged(true);

                if (seleccion.equals("Quimico")) {
                    lblEspecial.setText("Advertencia:");
                } else {
                    lblEspecial.setText("Etiqueta Eco:");
                }
            }
        });

        HBox filaTipo = new HBox(10, lblTipo, cmbTipo);

        //BOTONES PRINCIPALES
        Button btnAgregar = new Button("Agregar");
        Button btnEliminar = new Button("Eliminar");
        Button btnModificar = new Button("Modificar");
        Button btnLimpiar = new Button("Limpiar");
        
        HBox filaBtn = new HBox(20, btnAgregar, btnModificar, btnEliminar, btnLimpiar);

        //MENSAJE DE ERRORES
        lblMensaje = new Label("");

        //LOGICA DE LOS BOTONES
        
        //AGREGAR
        btnAgregar.setOnAction(e -> {
            if (txtNombre.getText().isEmpty() || txtConcentracion.getText().isEmpty() || 
                dtpVencimiento.getValue() == null || cmbTipo.getValue() == null || 
                txtEspecial.getText().isEmpty()) {
                
                lblMensaje.setText("Error: Complete todos los campos");
                lblMensaje.setTextFill(Color.RED);
                return;
            }

            try {
                String nombre = txtNombre.getText();
                String conc = txtConcentracion.getText();
                String fecha = dtpVencimiento.getValue().toString();
                String tipo = cmbTipo.getValue();
                String extra = txtEspecial.getText();

                Producto nuevo;
                if (tipo.equals("Quimico")) {
                    nuevo = new ProductoQuimico(nombre, conc, fecha, extra);
                } else {
                    nuevo = new ProductoEcologico(nombre, conc, fecha, extra);
                }

                gestor.agregarProducto(nuevo);

                listaVisual.getItems().clear();
                listaVisual.getItems().addAll(gestor.getListaProductos());
                
                lblMensaje.setText("Producto guardado");
                lblMensaje.setTextFill(Color.GREEN);
                
                btnLimpiar.fire();

            } catch (ProductoVencidoException | ProductoDuplicadoException ex) {
                lblMensaje.setText(ex.getMessage());
                lblMensaje.setTextFill(Color.ORANGE);
            } catch (Exception ex) {
                lblMensaje.setText("Error: " + ex.getMessage());
                lblMensaje.setTextFill(Color.RED);
            }
        });

        //CAPTURA DE INFORMACION DE LA LISTA
        listaVisual.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                txtNombre.setText(newVal.getNombre());
                txtConcentracion.setText(newVal.getConcentracion());
                dtpVencimiento.setValue(LocalDate.parse(newVal.getFechaVencimiento()));
                
                if (newVal instanceof ProductoQuimico) {
                    cmbTipo.setValue("Quimico");
                    txtEspecial.setText(((ProductoQuimico) newVal).getTipoAdvertencia());
                } else {
                    cmbTipo.setValue("Ecologico");
                    txtEspecial.setText(((ProductoEcologico) newVal).getEtiquetaEcologica());
                }
                cmbTipo.fireEvent(new javafx.event.ActionEvent());
            }
        });

        //MODIFICAR
        btnModificar.setOnAction(e -> {
            Producto seleccionado = listaVisual.getSelectionModel().getSelectedItem();
            
            if (seleccionado == null) {
                lblMensaje.setText("Seleccione un producto de la lista primero");
                lblMensaje.setTextFill(Color.ORANGE);
                return;
            }

            try {
                if (txtNombre.getText().isEmpty() || txtConcentracion.getText().isEmpty() || 
                    dtpVencimiento.getValue() == null || cmbTipo.getValue() == null || 
                    txtEspecial.getText().isEmpty()) {
                    
                    lblMensaje.setText("Error: Complete todos los campos");
                    lblMensaje.setTextFill(Color.RED);
                    return;
                }

                String nom = txtNombre.getText();
                String conc = txtConcentracion.getText();
                String fec = dtpVencimiento.getValue().toString();
                String tipo = cmbTipo.getValue();
                String extra = txtEspecial.getText();

                Producto productoModificado;
                if (tipo.equals("Quimico")) {
                    productoModificado = new ProductoQuimico(nom, conc, fec, extra);
                } else {
                    productoModificado = new ProductoEcologico(nom, conc, fec, extra);
                }

                gestor.modificarProducto(seleccionado, productoModificado);

                listaVisual.getItems().clear();
                listaVisual.getItems().addAll(gestor.getListaProductos());
                
                lblMensaje.setText("Modificado con exito");
                lblMensaje.setTextFill(Color.GREEN);
                
                btnLimpiar.fire(); 

            } catch (Exception ex) {
                lblMensaje.setText("Error: " + ex.getMessage());
                lblMensaje.setTextFill(Color.RED);
            }
        });

        //ELIMINAR
        btnEliminar.setOnAction(e -> {
            Producto seleccionado = listaVisual.getSelectionModel().getSelectedItem();
            if (seleccionado != null) {
                try {
                    gestor.eliminarProducto(seleccionado);
                    listaVisual.getItems().clear();
                    listaVisual.getItems().addAll(gestor.getListaProductos());
                    lblMensaje.setText("Eliminado");
                    lblMensaje.setTextFill(Color.BLUE);
                    btnLimpiar.fire();
                } catch (Exception ex) {
                    lblMensaje.setText("Error al eliminar");
                }
            } else {
                lblMensaje.setText("Seleccione uno de la lista");
                lblMensaje.setTextFill(Color.ORANGE);
            }
        });

        //LIMPIAR CAMPOS
        btnLimpiar.setOnAction(e -> {
            txtNombre.clear();
            txtConcentracion.clear();
            txtEspecial.clear();
            dtpVencimiento.setValue(null);
            cmbTipo.setValue(null);
            
            filaEspecial.setVisible(false);
            filaEspecial.setManaged(false);
            
            lblMensaje.setText("");
            txtNombre.requestFocus();
        });

        //FILTRAR PROXIMOS A VENCER
        Button btnFiltrar = new Button("Ver Proximos a Vencer");
        
        btnFiltrar.setOnAction(e -> {
            var listaFiltrada = gestor.filtrarProximosAVencer();

            Stage ventanaReporte = new Stage();
            VBox layoutReporte = new VBox(10);
            layoutReporte.setPadding(new Insets(20));
            
            Label lblRep = new Label("Productos por Vencer:");
            ListView<Producto> listRep = new ListView<>();
            listRep.getItems().addAll(listaFiltrada);
            
            Button btnExportarJson = new Button("Guardar JSON");
            Label lblMsgRep = new Label("");

            btnExportarJson.setOnAction(evt -> {
                try {
                    GestorJson exportador = new GestorJson();
                    exportador.guardar("vencimientos.json", listaFiltrada);
                    
                    lblMsgRep.setText("Guardado en vencimientos.json");
                    lblMsgRep.setTextFill(Color.GREEN);
                } catch (IOException ex) {
                    lblMsgRep.setText("Error guardando");
                }
            });

            layoutReporte.getChildren().addAll(lblRep, listRep, btnExportarJson, lblMsgRep);
            Scene sceneRep = new Scene(layoutReporte, 400, 400);
            ventanaReporte.setScene(sceneRep);
            ventanaReporte.setTitle("Reporte Vencimientos");
            ventanaReporte.show();
        });

        VBox contFormulario = new VBox(10,
                lblTituloFormulario,
                filaNombre, filaConc, filaFecha, filaTipo, filaEspecial,
                filaBtn
        );
        contFormulario.setPadding(new Insets(10));

        VBox layoutPrincipal = new VBox(20);
        layoutPrincipal.setPadding(new Insets(20));
        layoutPrincipal.getChildren().addAll(
                encabezado, listaVisual, 
                contFormulario, btnFiltrar, lblMensaje
        );

        Scene scene = new Scene(layoutPrincipal, 500, 750);
        stage.setScene(scene);
        stage.setTitle("Tienda de Limpieza");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}