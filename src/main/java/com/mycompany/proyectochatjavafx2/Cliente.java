package com.mycompany.proyectochatjavafx2;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Cliente extends Application {

    // Direccion servidor
    final String HOST = "192.168.208.10";

    // Puerto servidor
    final int PUERTO = 5000;

    // Area mensajes
    TextArea areaMensajes;

    // Campo mensaje
    TextField campoMensaje;

    // Socket cliente
    Socket socket;

    // Flujo entrada
    DataInputStream entrada;

    // Flujo salida
    DataOutputStream salida;

    // Nombre usuario
    String nombreUsuario;

    @Override
    public void start(Stage stage) {

        // Pedir nombre
        TextInputDialog dialogo = new TextInputDialog();

        dialogo.setTitle("Nombre");

        dialogo.setHeaderText("Escribe tu nombre");

        dialogo.setContentText("Nombre:");

        // Guardar nombre
        nombreUsuario = dialogo.showAndWait().orElse("Usuario");

        // Area mensajes
        areaMensajes = new TextArea();

        // No editar
        areaMensajes.setEditable(false);

        // Campo texto
        campoMensaje = new TextField();

        // Boton enviar
        Button botonEnviar = new Button("Enviar");

        // Evento boton
        botonEnviar.setOnAction(e -> {

            enviarMensaje();

        });

        // Layout simple
        VBox root = new VBox();

        root.setSpacing(10);

        root.setPadding(new Insets(10));

        // Agregar componentes
        root.getChildren().addAll(areaMensajes, campoMensaje, botonEnviar);

        // Crear escena
        Scene scene = new Scene(root, 400, 300);

        // Configurar ventana
        stage.setTitle("Chat Cliente");

        stage.setScene(scene);

        // Mostrar ventana
        stage.show();

        // Conectar servidor
        conectarServidor();

    }

    // Metodo conectar
    public void conectarServidor() {

        try {

            // Crear socket
            socket = new Socket(HOST, PUERTO);

            // Crear entrada
            entrada = new DataInputStream(socket.getInputStream());

            // Crear salida
            salida = new DataOutputStream(socket.getOutputStream());

            // Mensaje conexion
            areaMensajes.appendText("Conectado al servidor\n");

            // Mostrar nombre
            areaMensajes.appendText("Nombre: " + nombreUsuario + "\n");

            // Crear hilo escucha
            EscucharMensajes hilo = new EscucharMensajes(entrada, areaMensajes);

            // Iniciar hilo
            hilo.start();

        } catch (IOException e) {

            areaMensajes.appendText("Error conexion\n");

        }

    }

    // Metodo enviar mensaje
    public void enviarMensaje() {

        try {

            // Obtener mensaje
            String mensaje = campoMensaje.getText();

            // Crear mensaje completo
            String mensajeCompleto = nombreUsuario + ": " + mensaje;

            // Mostrar mensaje
            areaMensajes.appendText("Yo: " + mensaje + "\n");

            // Enviar mensaje
            salida.writeUTF(mensajeCompleto);

            // Limpiar campo
            campoMensaje.clear();

        } catch (IOException e) {

            areaMensajes.appendText("Error envio\n");

        }

    }

    // Main
    public static void main(String[] args) {

        launch(args);

    }

}