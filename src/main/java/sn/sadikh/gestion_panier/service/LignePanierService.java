package sn.sadikh.gestion_panier.service;

import sn.sadikh.gestion_panier.model.LignePanier;
import sn.sadikh.gestion_panier.model.Produit;
import sn.sadikh.gestion_panier.repository.ILignePanierDAO;
import sn.sadikh.gestion_panier.repository.IProduitDAO;

import java.util.List;

public class LignePanierService {
    private ILignePanierDAO dao ;

    public LignePanierService(ILignePanierDAO dao) {
        this.dao = dao;
    }

    public void ajouter(LignePanier p) {
        dao.save(p);
    }

    // READ (Tous)
    public List<LignePanier> listerTout() {
        return dao.getAll();
    }

    // UPDATE
    public void modifier(LignePanier p) {
        dao.update(p);
    }

    // DELETE
    public void supprimer(int id) {
        dao.delete(dao.findById(id));
    }
}
