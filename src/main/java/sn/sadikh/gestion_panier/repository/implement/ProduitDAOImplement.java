package sn.sadikh.gestion_panier.repository.implement;

import sn.sadikh.gestion_panier.model.Produit;
import sn.sadikh.gestion_panier.repository.IProduitDAO;

public class ProduitDAOImplement extends GenericDAOImplement<Produit>  implements IProduitDAO {
    public ProduitDAOImplement() {
        super(Produit.class);
    }
}
