package sn.sadikh.gestion_panier.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import sn.sadikh.gestion_panier.model.Panier;
import sn.sadikh.gestion_panier.model.Produit;
import sn.sadikh.gestion_panier.repository.IPanierDAO;
import sn.sadikh.gestion_panier.repository.IProduitDAO;
import sn.sadikh.gestion_panier.repository.implement.PanierDAOImplement;
import sn.sadikh.gestion_panier.repository.implement.ProduitDAOImplement;
import sn.sadikh.gestion_panier.service.PanierService;
import sn.sadikh.gestion_panier.service.ProduitService;
import sn.sadikh.gestion_panier.utilitaire.HandleFles;

import java.time.LocalDate;
import java.util.List;

public class PanierController {
    private final IPanierDAO panierDAO = new PanierDAOImplement();
    private final PanierService panierService = new PanierService(panierDAO);
    @FXML
    private TextField txtNom ;
    @FXML
    private DatePicker dtCreation ;

    @FXML
    private Panier createProduit(){
        Panier p = new Panier();
        p.setNomComplet(txtNom.getText());
        p.setDateCreation(dtCreation.getValue());
        return p ;
    }
    @FXML
    private void enregistrer(){
        panierService.ajouter(createProduit());
        chargerDonnees();
        annuler();
        HandleFles.messageBox("Enregistrement", Alert.AlertType.INFORMATION,"Enregistrement effectue avec succes");
    }
    private  void annuler(){
        txtNom.clear();
        dtCreation.cancelEdit();
    }

    @FXML
    private TableView<Panier> table ;

    @FXML
    private TableColumn<Panier,Integer> colId;
    @FXML
    private TableColumn<Panier,String> colNom;
    @FXML
    private TableColumn<Panier, LocalDate> colCreation;
    @FXML
    private ObservableList<Panier> paniers ;
    @FXML
    private void initialize() {
        // 1. Initialiser la liste UNE SEULE FOIS [cite: 16]
        paniers = FXCollections.observableArrayList();

        // 2. Lier la liste à la table immédiatement
        table.setItems(paniers);

        // 3. Configurer les colonnes [cite: 16]
        colNom.setCellValueFactory(new PropertyValueFactory<>("nomComplet"));
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCreation.setCellValueFactory(new PropertyValueFactory<>("dateCreation"));
        chargerDonnees();
    }

    private void chargerDonnees() {
        // On ne fait PAS etudiants = ...
        // On modifie le CONTENU de la liste existante
        List<Panier> listeDb = panierService.listerTout();
        paniers.setAll(listeDb);
    }

}
