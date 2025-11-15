package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

/**
 * Controller layer: mediates between the view (FXML) and the model.
 */
public class HelloController {

    private final HelloModel model = new HelloModel(new NtfyConnectionImpl());
    
    @FXML
    public ListView<NtfyMessageDto> messageView;

    @FXML
    private Label messageLabel;

    @FXML
    private TextField usernameTextField;

    @FXML
    private TextField messageTextField;

    @FXML
    private void initialize() {
        // Validera att alla FXML-komponenter är korrekt injicerade
        if (usernameTextField == null) {
            System.err.println("VARNING: usernameTextField är inte kopplat från FXML!");
        }
        if (messageTextField == null) {
            System.err.println("VARNING: messageTextField är inte kopplat från FXML!");
        }
        if (messageView == null) {
            System.err.println("VARNING: messageView är inte kopplat från FXML!");
            return;
        }
        
        if (messageLabel != null) {
            messageLabel.setText(model.getGreeting());
        }
        
        messageView.setItems(model.getMessages());

        // Konfigurera ListView
        messageView.setCellFactory(listView -> new ListCell<NtfyMessageDto>() {
            @Override
            protected void updateItem(NtfyMessageDto item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null || item.message() == null) {
                    setText(null);
                } else {
                    // Visa alla meddelanden som innehåller ett kolon (username: message format)
                    setText(item.message());
                }
            }
        });
    }

    public void sendMessage(ActionEvent actionEvent) {
        // Säkerhetscheck för att undvika NullPointerException
        if (usernameTextField == null || messageTextField == null) {
            System.err.println("FEL: TextField-komponenter är inte korrekt kopplade från FXML!");
            return;
        }
        
        String username = usernameTextField.getText();
        String message = messageTextField.getText();

        // Hantera tom användarnamn
        if (username == null || username.trim().isEmpty()) {
            username = "Anonym";
        }

        if (message != null && !message.trim().isEmpty()) {
            String fullMessage = username.trim() + ": " + message;
            model.setMessageToSend(fullMessage);
            model.sendMessage(fullMessage);
            messageTextField.clear();
        }
    }
}
