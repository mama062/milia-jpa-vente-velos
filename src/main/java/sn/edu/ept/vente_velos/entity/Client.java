package sn.edu.ept.vente_velos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "client")
@Getter
@Setter
public class Client extends Personne {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "rue", column = @Column(name = "ADRESSE")),
            @AttributeOverride(name = "ville", column = @Column(name = "VILLE")),
            @AttributeOverride(name = "etat", column = @Column(name = "ETAT")),
            @AttributeOverride(name = "codeZip", column = @Column(name = "CODE_ZIP"))
    })
    private Adresse adresse;

}
