package sn.sadikh.gestion_panier;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import sn.sadikh.gestion_panier.utilitaire.Navigation;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }



    @FXML
    private StackPane stackPane;

    @FXML
    protected void afficherFormProduit(){
        Navigation.loadView("Produit.fxml",stackPane);
    }
    @FXML
    protected void afficherFormPanier(){
        Navigation.loadView("Panier.fxml",stackPane);
    }
    @FXML
    protected void afficherFormLignePanier(){
        Navigation.loadView("Ligne.fxml",stackPane);
    }
}