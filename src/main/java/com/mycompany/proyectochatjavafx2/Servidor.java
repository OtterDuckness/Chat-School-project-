package com.mycompany.proyectochatjavafx2;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Servidor extends Application {

    // Puerto servidor
    final int PUERTO = 5000;

    // Area mensajes
    TextArea areaMensajes;

    // Campo mensaje
    TextField campoMensaje;

    // Cliente actual
    static ClienteHandler clienteActual;

    @Override
    public void start(Stage stage) {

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
        stage.setTitle("Chat Servidor");

        stage.setScene(scene);

        // Mostrar ventana
        stage.show();

        // Iniciar servidor
        iniciarServidor();

    }

    // Metodo iniciar servidor
    public void iniciarServidor() {

        Thread hiloServidor = new Thread(() -> {

            try {

                // Crear servidor
                ServerSocket servidor = new ServerSocket(PUERTO);

                // Actualizar GUI
                Platform.runLater(() -> {

                    areaMensajes.appendText("Servidor iniciado\n");

                });

                // Esperar clientes
                while (true) {

                    // Esperando cliente
                    Platform.runLater(() -> {

                        areaMensajes.appendText("Esperando cliente...\n");

                    });

                    // Aceptar cliente
                    Socket cliente = servidor.accept();

                    // Cliente conectado
                    Platform.runLater(() -> {

                        areaMensajes.appendText("Cliente conectado\n");

                    });

                    // Crear hilo cliente
                    ClienteHandler hilo = new ClienteHandler(cliente, areaMensajes);

                    // Guardar cliente actual
                    clienteActual = hilo;

                    // Iniciar hilo
                    hilo.start();

                }

            } catch (IOException e) {

                Platform.runLater(() -> {

                    areaMensajes.appendText("Error servidor\n");

                });

            }

        });

        // Iniciar hilo
        hiloServidor.start();

    }

    // Metodo enviar mensaje
    public void enviarMensaje() {

        try {

            // Obtener mensaje
            String mensaje = campoMensaje.getText();

            // Verificar cliente
            if (clienteActual != null) {

                // Enviar mensaje
                clienteActual.enviarMensajeServidor(mensaje);

                // Mostrar mensaje
                areaMensajes.appendText("Servidor: " + mensaje + "\n");

            }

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