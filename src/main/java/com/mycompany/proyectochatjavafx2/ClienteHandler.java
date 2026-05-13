package com.mycompany.proyectochatjavafx2;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

import javafx.application.Platform;
import javafx.scene.control.TextArea;

public class ClienteHandler extends Thread {

    // Socket cliente
    private Socket cliente;

    // Flujo entrada
    private DataInputStream entrada;

    // Flujo salida
    private DataOutputStream salida;

    // Area mensajes servidor
    private TextArea areaMensajes;

    // Constructor
    public ClienteHandler(Socket cliente, TextArea areaMensajes) {

        this.cliente = cliente;

        this.areaMensajes = areaMensajes;

    }

    @Override
    public void run() {

        try {

            // Crear entrada
            entrada = new DataInputStream(cliente.getInputStream());

            // Crear salida
            salida = new DataOutputStream(cliente.getOutputStream());

            // Escuchar mensajes
            while (true) {

                // Leer mensaje
                String mensajeCliente = entrada.readUTF();

                // Mostrar en GUI
                Platform.runLater(() -> {

                    areaMensajes.appendText(mensajeCliente + "\n");

                });

            }

        } catch (IOException e) {

            Platform.runLater(() -> {

                areaMensajes.appendText("Cliente desconectado\n");

            });

        }

    }

    // Metodo enviar mensaje
    public void enviarMensajeServidor(String mensaje) throws IOException {

        // Enviar mensaje
        salida.writeUTF(mensaje);

    }

}