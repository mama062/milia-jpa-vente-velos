package sn.edu.ept.vente_velos.controller;

import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/stocks")
public class StockController {

    private final JdbcTemplate jdbcTemplate;

    public StockController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/restants")
    public List<Map<String, Object>> stockRestantParProduit() {
        List<Map<String, Object>> stocks = jdbcTemplate.queryForList(
                "SELECT PRODUIT_ID AS produitId, SUM(QUANTITE) AS stockRestant "
                        + "FROM production.stock "
                        + "GROUP BY PRODUIT_ID "
                        + "ORDER BY PRODUIT_ID");
        System.out.println("=== Stock restant par produit ===");
        stocks.forEach(System.out::println);
        return stocks;
    }
}
