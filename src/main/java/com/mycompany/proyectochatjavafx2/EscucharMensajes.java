package com.mycompany.proyectochatjavafx2;

import java.io.DataInputStream;
import java.io.IOException;

import javafx.application.Platform;
import javafx.scene.control.TextArea;

public class EscucharMensajes extends Thread {

    // Flujo de entrada
    private DataInputStream entrada;

    // Area de mensajes
    private TextArea areaMensajes;

    // Constructor
    public EscucharMensajes(DataInputStream entrada, TextArea areaMensajes) {

        this.entrada = entrada;
        this.areaMensajes = areaMensajes;

    }

    @Override
    public void run() {

        try {

            // Escuchar mensajes siempre
            while (true) {

                // Leer mensaje del servidor
                String mensaje = entrada.readUTF();

                // Actualizar GUI
                Platform.runLater(() -> {

                    areaMensajes.appendText("Servidor: " + mensaje + "\n");

                });

            }

        } catch (IOException e) {

            Platform.runLater(() -> {

                areaMensajes.appendText("Conexion cerrada\n");

            });

        }

    }

}