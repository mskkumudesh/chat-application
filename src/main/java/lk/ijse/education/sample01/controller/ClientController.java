package lk.ijse.education.sample01.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.*;
import java.net.Socket;

public class ClientController {
    @FXML
    private TextField usernameField;
    @FXML
    private Button connectBtn;
    @FXML
    private TextArea chatArea;
    @FXML
    private TextField messageField;
    @FXML
    private Button sendBtn;

    private Socket socket;
    private PrintWriter writer;
    private BufferedReader reader;
    private boolean connected = false;

    @FXML
    private void connectToServer() {
        if (!connected) {
            String username = usernameField.getText().trim();
            if (username.isEmpty()) {
                chatArea.appendText("Please enter a username!\n");
                return;
            }

            try {
                socket = new Socket("localhost", 5000);
                writer = new PrintWriter(socket.getOutputStream(), true);
                reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                writer.println(username);
                connected = true;
                sendBtn.setDisable(false);
                connectBtn.setText("Disconnect");

                chatArea.appendText("Connected as " + username + "\n");

                new Thread(this::listenForMessages).start();

            } catch (IOException e) {
                chatArea.appendText("Error connecting to server.\n");
            }
        } else {
            disconnect();
        }
    }

    private void listenForMessages() {
        try {
            String message;
            while ((message = reader.readLine()) != null) {
                String msg = message;
                Platform.runLater(() -> chatArea.appendText(msg + "\n"));
            }
        } catch (IOException e) {
            Platform.runLater(() -> chatArea.appendText("Connection lost.\n"));
        }
    }

    @FXML
    private void sendMessage() {
        String msg = messageField.getText().trim();
        if (!msg.isEmpty() && writer != null) {
            writer.println(msg);
            messageField.clear();
        }
    }

    private void disconnect() {
        try {
            if (socket != null) socket.close();
        } catch (IOException ignored) {}
        connected = false;
        sendBtn.setDisable(true);
        connectBtn.setText("Connect");
        chatArea.appendText("Disconnected.\n");
    }
}
