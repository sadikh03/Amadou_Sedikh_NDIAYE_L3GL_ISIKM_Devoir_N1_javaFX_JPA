package sn.sadikh.gestion_panier.model;

import lombok.Data;

import javax.persistence.*;

@Data
@Entity
public class LignePanier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id ;
    private int quantite ;
    @ManyToOne
    @JoinColumn(name = "produit_id" , nullable = false)
    private Produit produit;

    @ManyToOne
    @JoinColumn(name = "panier_id" , nullable = false)
    private Panier panier;
}
