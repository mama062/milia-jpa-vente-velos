package sn.edu.ept.vente_velos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class ArticleCommandeId implements Serializable {

    @Column(name = "NUMERO_COMMANDE")
    private Integer numeroCommande;

    @Column(name = "LIGNE")
    private Integer ligne;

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
