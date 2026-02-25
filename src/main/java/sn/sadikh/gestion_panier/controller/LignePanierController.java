package sn.sadikh.gestion_panier.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import sn.sadikh.gestion_panier.model.LignePanier;
import sn.sadikh.gestion_panier.model.Panier;
import sn.sadikh.gestion_panier.model.Produit;
import sn.sadikh.gestion_panier.repository.ILignePanierDAO;
import sn.sadikh.gestion_panier.repository.IPanierDAO;
import sn.sadikh.gestion_panier.repository.IProduitDAO;
import sn.sadikh.gestion_panier.repository.implement.LignePagnerDAOImplement;
import sn.sadikh.gestion_panier.repository.implement.PanierDAOImplement;
import sn.sadikh.gestion_panier.repository.implement.ProduitDAOImplement;
import sn.sadikh.gestion_panier.service.LignePanierService;
import sn.sadikh.gestion_panier.service.PanierService;
import sn.sadikh.gestion_panier.service.ProduitService;
import sn.sadikh.gestion_panier.utilitaire.HandleFles;

import java.time.LocalDate;

public class LignePanierController {
    private LignePanier ligneSelected = null ;

    private final ILignePanierDAO lignePanierDAO = new LignePagnerDAOImplement();
    private final LignePanierService lignePanierService = new LignePanierService(lignePanierDAO);
    private final IProduitDAO etudiantDAO = new ProduitDAOImplement();
    private final ProduitService produitService = new ProduitService(etudiantDAO);
    private  final IPanierDAO panierDAO = new PanierDAOImplement();
    private final PanierService panierService = new PanierService(panierDAO);
//    private final PdfService pdfService = new PdfService();
//    private final EmailService emailService = new EmailService();

    @FXML
    private ComboBox<Produit> cbProduit;
    @FXML private ComboBox<Panier> cbPanier;
    @FXML private TextField txtQuantite;
    @FXML private TableView<LignePanier> table;
    @FXML private TableColumn<LignePanier, Integer> colId;
    @FXML private TableColumn<LignePanier, String> colProduit;
    @FXML private TableColumn<LignePanier, String> colPanier;
    @FXML private TableColumn<LignePanier, Integer> colQuantite;
    @FXML private Button btnEnregistrer ;

    private ObservableList<LignePanier> lignePaniers;

    @FXML
    private void initialize() {
        lignePaniers = FXCollections.observableArrayList();
        table.setItems(lignePaniers);

        table.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                this.ligneSelected= table.getSelectionModel().getSelectedItem();
                if (ligneSelected != null) {
                    txtQuantite.setText(String.valueOf(ligneSelected.getQuantite()));
                    cbProduit.setValue(ligneSelected.getProduit());
                    cbPanier.setValue(ligneSelected.getPanier());
                    btnEnregistrer.setDisable(true);
                }
            }
        });

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colQuantite.setCellValueFactory(new PropertyValueFactory<>("quantite"));

        // Affichage des noms au lieu des objets
        colProduit.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getProduit().getLibelle()));
        colPanier.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getPanier().getNomComplet()));

        chargerDonnees();
    }

    private void chargerDonnees() {
        cbProduit.setItems(FXCollections.observableArrayList(produitService.listerTout()));
        cbPanier.setItems(FXCollections.observableArrayList(panierService.listerTout()));
        lignePaniers.setAll(lignePanierService.listerTout());
    }

    @FXML
    private void enregistrer() {
        LignePanier l = new LignePanier();
        l.setProduit(cbProduit.getValue());
        l.setPanier(cbPanier.getValue());
        l.setQuantite(Integer.parseInt(txtQuantite.getText()));

        lignePanierService.ajouter(l);
        chargerDonnees();
        annuler();
        HandleFles.messageBox("Enregistrement", Alert.AlertType.INFORMATION,"Enregistrement effectue avec succes");
    }

    @FXML
    private void annuler() {
        cbProduit.setValue(null);
        cbPanier.setValue(null);
        txtQuantite.clear();
    }

    @FXML
    private void modifier() {
        if (ligneSelected != null) {
            ligneSelected.setQuantite(Integer.parseInt(txtQuantite.getText()));
            ligneSelected.setProduit(cbProduit.getValue());
            ligneSelected.setPanier(cbPanier.getValue());

            lignePanierService.modifier(ligneSelected);
            ligneSelected = null ;
            btnEnregistrer.setDisable(false);
            chargerDonnees();
            annuler();
        }
    }

    @FXML
    private void supprimer() {
        if (ligneSelected != null) {
            lignePanierService.supprimer(ligneSelected.getId());
            ligneSelected = null ;
            btnEnregistrer.setDisable(false);
            chargerDonnees();
        }
    }
}
