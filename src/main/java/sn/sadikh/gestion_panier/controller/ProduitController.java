package sn.sadikh.gestion_panier.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import sn.sadikh.gestion_panier.model.Produit;
import sn.sadikh.gestion_panier.repository.IProduitDAO;
import sn.sadikh.gestion_panier.repository.implement.ProduitDAOImplement;
import sn.sadikh.gestion_panier.service.ProduitService;
import sn.sadikh.gestion_panier.utilitaire.HandleFles;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class ProduitController {
    private Produit produitSelected = null ;
    private final IProduitDAO produitDAO = new ProduitDAOImplement();
    private final ProduitService produitService = new ProduitService(produitDAO);
    @FXML
    private TextField txtLibelle ;
    @FXML
    private TextField txtPrix ;
    @FXML
    private TextField txtQunatite ;
    @FXML
    private DatePicker dtPeremtion ;
    @FXML
    private Button btnEnregistrer ;

    private Produit createProduit(){
        Produit p = new Produit();
        p.setLibelle(txtLibelle.getText());
        p.setPrix(Float.parseFloat(txtPrix.getText()));
        p.setQuantite(Integer.parseInt(txtQunatite.getText()));
        p.setDatePeremtion(dtPeremtion.getValue());
        return p ;
    }
    @FXML
    private void enregistrer(){
        produitService.ajouter(createProduit());
        chargerDonnees();
        annuler();
        HandleFles.messageBox("Enregistrement", Alert.AlertType.INFORMATION,"Enregistrement effectue avec succes");
    }

    @FXML
    private void annuler(){
        txtPrix.clear();
        txtLibelle.clear();
        txtQunatite.clear();
        dtPeremtion.cancelEdit();
        produitSelected = null ;
    }

    @FXML
    private void modifier() {
        if (produitSelected != null) {
            produitSelected.setPrix(Float.parseFloat(txtPrix.getText()));
            produitSelected.setLibelle(txtLibelle.getText());
            produitSelected.setQuantite(Integer.parseInt(txtQunatite.getText()));
            produitSelected.setDatePeremtion(dtPeremtion.getValue());

            produitService.modifier(produitSelected);
            produitSelected = null ;
            btnEnregistrer.setDisable(false);
            chargerDonnees();
            annuler();
        }
    }

    @FXML
    private void supprimer() {
        Optional<ButtonType> option = HandleFles.messageBoxConfirmation("Suppression","Voulez-vous vraimment supprimer ce produit ? ?");
        if(option.isPresent() && option.get() == ButtonType.OK){
            if (produitSelected != null) {
                produitService.supprimer(produitSelected.getId());
                produitSelected = null ;
                btnEnregistrer.setDisable(false);
                chargerDonnees();
            }
        }

    }

    @FXML
    private TableView<Produit> table ;

    @FXML
    private TableColumn<Produit,Integer> colId;
    @FXML
    private TableColumn<Produit,String> colLibelle;
    @FXML
    private TableColumn<Produit, Float> colPrix;
    @FXML
    private TableColumn<Produit, LocalDate> colDatePeremtion;
    @FXML
    private TableColumn<Produit, Integer> colQuantite;
    @FXML
    private ObservableList<Produit> produits ;
    @FXML
    private void initialize() {
        // 1. Initialiser la liste UNE SEULE FOIS [cite: 16]
        produits = FXCollections.observableArrayList();

        // 2. Lier la liste à la table immédiatement
        table.setItems(produits);

        table.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                this.produitSelected= table.getSelectionModel().getSelectedItem();
                if (produitSelected != null) {
                    txtLibelle.setText(String.valueOf(produitSelected.getLibelle()));
                    txtPrix.setText(String.valueOf(produitSelected.getPrix()));
                    txtQunatite.setText(String.valueOf(produitSelected.getQuantite()));
                    dtPeremtion.setValue(produitSelected.getDatePeremtion());
                    btnEnregistrer.setDisable(true);
                }
            }
        });

        // 3. Configurer les colonnes [cite: 16]
        colLibelle.setCellValueFactory(new PropertyValueFactory<>("libelle"));
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colPrix.setCellValueFactory(new PropertyValueFactory<>("prix"));
        colQuantite.setCellValueFactory(new PropertyValueFactory<>("quantite"));
        colDatePeremtion.setCellValueFactory(new PropertyValueFactory<>("datePeremtion"));

        chargerDonnees();
    }

    private void chargerDonnees() {
        // On ne fait PAS etudiants = ...
        // On modifie le CONTENU de la liste existante
        List<Produit> listeDb = produitService.listerTout();
        produits.setAll(listeDb);
    }
}
