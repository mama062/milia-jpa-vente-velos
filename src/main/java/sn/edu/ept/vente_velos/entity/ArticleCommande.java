package sn.edu.ept.vente_velos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "article_commande")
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

    public ArticleCommandeId getId() {
        return id;
    }

    public void setId(ArticleCommandeId id) {
        this.id = id;
    }

    public Commande getCommande() {
        return commande;
    }

    public void setCommande(Commande commande) {
        this.commande = commande;
    }

    public Integer getProduitId() {
        return produitId;
    }

    public void setProduitId(Integer produitId) {
        this.produitId = produitId;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public BigDecimal getPrixDepart() {
        return prixDepart;
    }

    public void setPrixDepart(BigDecimal prixDepart) {
        this.prixDepart = prixDepart;
    }

    public BigDecimal getRemise() {
        return remise;
    }

    public void setRemise(BigDecimal remise) {
        this.remise = remise;
    }
}
