package sn.edu.ept.vente_velos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.ept.vente_velos.entity.Employe;

public interface EmployeRepository extends JpaRepository<Employe, Integer> {
}
