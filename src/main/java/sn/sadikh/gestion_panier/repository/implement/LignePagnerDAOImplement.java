package sn.sadikh.gestion_panier.repository.implement;

import sn.sadikh.gestion_panier.model.LignePanier;
import sn.sadikh.gestion_panier.repository.ILignePanierDAO;

public class LignePagnerDAOImplement extends GenericDAOImplement<LignePanier> implements ILignePanierDAO {
    public LignePagnerDAOImplement() {
        super(LignePanier.class);
    }
}
