package sn.sadikh.gestion_panier.service;

import sn.sadikh.gestion_panier.model.Produit;
import sn.sadikh.gestion_panier.repository.IProduitDAO;

import java.time.LocalDate;
import java.util.List;

public class ProduitService {
    private IProduitDAO dao ;
    public ProduitService(IProduitDAO iProduitDAO){
        this.dao = iProduitDAO ;
    }

    public void ajouter(Produit p) {
        dao.save(p);
    }

    // READ (Tous)
    public List<Produit> listerTout() {
        return dao.getAll();
    }

    // UPDATE
    public void modifier(Produit p) {
        dao.update(p);
    }

    // DELETE
    public void supprimer(int id) {
        dao.delete(dao.findById(id));
    }
}
