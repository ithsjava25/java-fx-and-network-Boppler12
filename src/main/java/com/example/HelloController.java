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
    public ListView<NtfyMessageDto> messageView;

    @FXML
    private Label messageLabel;

    @FXML
    private TextField usernameTextField;

    @FXML
    private TextField messageTextField;

    @FXML
    private void initialize() {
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
                    // Kontrollera om meddelandet innehåller "user"
                    if (item.message().matches(".*user.*")) {
                        // Visa meddelanden som innehåller "user"
                        setText(item.message());
                    } else {
                        // Dölj andra meddelanden
                        setText(null);
                        setGraphic(null);
                    }
                }
            }
        });
    }

    public void sendMessage(ActionEvent actionEvent) {
        String username = usernameTextField.getText();
        String message = messageTextField.getText();

        if (message != null && !message.trim().isEmpty()) {
            String fullMessage = username + ": " + message;
            model.sendMessage(fullMessage);
            messageTextField.clear();
        }
    }
}
