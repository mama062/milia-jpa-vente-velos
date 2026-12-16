package sn.edu.ept.vente_velos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class Adresse {

    @Column(name = "ADRESSE")
    private String rue;

    @Column(name = "VILLE")
    private String ville;

    @Column(name = "ETAT")
    private String etat;

    @Column(name = "CODE_ZIP")
    private String codeZip;
}
