package sn.edu.ept.vente_velos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "employe")
@Getter
@Setter
public class Employe extends Personne {

    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "ACTIF", nullable = false)
    private Byte actif;

    @ManyToOne
    @JoinColumn(name = "MAGASIN_ID", nullable = false)
    private Magasin magasin;

    @ManyToOne
    @JoinColumn(name = "MANAGER_ID")
    private Employe manager;

}
