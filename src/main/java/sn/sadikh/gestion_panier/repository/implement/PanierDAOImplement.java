package sn.sadikh.gestion_panier.repository.implement;

import sn.sadikh.gestion_panier.model.Panier;
import sn.sadikh.gestion_panier.repository.IPanierDAO;

public class PanierDAOImplement  extends GenericDAOImplement<Panier> implements IPanierDAO {
    public PanierDAOImplement() {
        super(Panier.class);
    }
}
