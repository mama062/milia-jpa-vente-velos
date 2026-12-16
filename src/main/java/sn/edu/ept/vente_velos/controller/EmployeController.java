package sn.edu.ept.vente_velos.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.edu.ept.vente_velos.entity.Employe;
import sn.edu.ept.vente_velos.repository.EmployeRepository;

@RestController
@RequestMapping("/employes")
public class EmployeController {

    private final EmployeRepository employeRepository;

    public EmployeController(EmployeRepository employeRepository) {
        this.employeRepository = employeRepository;
    }

    @GetMapping
    public List<Employe> listerEmployes() {
        return employeRepository.findAll();
    }
}
