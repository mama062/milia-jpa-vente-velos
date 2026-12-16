package sn.edu.ept.vente_velos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "article_commande")
@Getter
@Setter
public class ArticleCommande {

    @EmbeddedId
    private ArticleCommandeId id;

    @MapsId("numeroCommande")
    @ManyToOne
    @JoinColumn(name = "NUMERO_COMMANDE", nullable = false)
    private Commande commande;

    @Column(name = "PRODUIT_ID", nullable = false)
    private Integer produitId;

    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite;

    @Column(name = "PRIX_DEPART", nullable = false)
    private BigDecimal prixDepart;

    @Column(name = "REMISE", nullable = false)
    private BigDecimal remise;

}
