package sn.sadikh.gestion_panier.service;

import sn.sadikh.gestion_panier.model.Panier;
import sn.sadikh.gestion_panier.model.Produit;
import sn.sadikh.gestion_panier.repository.IPanierDAO;
import sn.sadikh.gestion_panier.repository.IProduitDAO;

import java.util.List;

public class PanierService {
    private IPanierDAO dao ;
    public PanierService(IPanierDAO iPanierDAO){
        this.dao = iPanierDAO ;
    }

    public void ajouter(Panier p) {
        dao.save(p);
    }

    // READ (Tous)
    public List<Panier> listerTout() {
        return dao.getAll();
    }


}
