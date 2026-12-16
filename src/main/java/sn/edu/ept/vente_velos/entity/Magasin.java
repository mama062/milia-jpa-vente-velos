package sn.edu.ept.vente_velos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "magasin")
@Getter
@Setter
public class Magasin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;

    @Column(name = "NOM", nullable = false)
    private String nom;

    @Column(name = "TELEPHONE")
    private String telephone;

    @Column(name = "EMAIL")
    private String email;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "rue", column = @Column(name = "ADRESSE")),
            @AttributeOverride(name = "ville", column = @Column(name = "VILLE")),
            @AttributeOverride(name = "etat", column = @Column(name = "ETAT")),
            @AttributeOverride(name = "codeZip", column = @Column(name = "CODE_ZIP"))
    })
    private Adresse adresse;

}
