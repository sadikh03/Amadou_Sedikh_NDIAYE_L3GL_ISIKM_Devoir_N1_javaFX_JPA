package sn.sadikh.gestion_panier.utilitaire;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.Optional;

public class HandleFles {
    public static void messageBox(String title , Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.setHeaderText(null);
        alert.show();
    }
    public static Optional<ButtonType> messageBoxConfirmation(String title , String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.setHeaderText(null);
        return alert.showAndWait();
    }
}
