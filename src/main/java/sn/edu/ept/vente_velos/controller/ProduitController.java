package sn.edu.ept.vente_velos.controller;

import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/produits")
public class ProduitController {

    private final JdbcTemplate jdbcTemplate;

    public ProduitController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping
    public List<Map<String, Object>> listerProduits() {
        List<Map<String, Object>> produits = jdbcTemplate.queryForList("SELECT * FROM production.produit");
        System.out.println("=== Liste des produits ===");
        produits.forEach(System.out::println);
        return produits;
    }
}
