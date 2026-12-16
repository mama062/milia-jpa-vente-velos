package sn.edu.ept.vente_velos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ArticleCommandeId implements Serializable {

    @Column(name = "NUMERO_COMMANDE")
    private Integer numeroCommande;

    @Column(name = "LIGNE")
    private Integer ligne;

    public Integer getNumeroCommande() {
        return numeroCommande;
    }

    public void setNumeroCommande(Integer numeroCommande) {
        this.numeroCommande = numeroCommande;
    }

    public Integer getLigne() {
        return ligne;
    }

    public void setLigne(Integer ligne) {
        this.ligne = ligne;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ArticleCommandeId that = (ArticleCommandeId) o;
        return Objects.equals(numeroCommande, that.numeroCommande) && Objects.equals(ligne, that.ligne);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroCommande, ligne);
    }
}
