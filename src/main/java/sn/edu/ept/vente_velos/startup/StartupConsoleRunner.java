package sn.edu.ept.vente_velos.startup;

import java.util.List;
import java.util.Map;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.jdbc.core.JdbcTemplate;
import sn.edu.ept.vente_velos.entity.Employe;
import sn.edu.ept.vente_velos.repository.EmployeRepository;

@Component
public class StartupConsoleRunner implements CommandLineRunner {

    private final EmployeRepository employeRepository;
    private final JdbcTemplate jdbcTemplate;

    public StartupConsoleRunner(EmployeRepository employeRepository, JdbcTemplate jdbcTemplate) {
        this.employeRepository = employeRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(String... args) {
        List<Employe> employes = employeRepository.findAll();
        System.out.println("=== Démarrage : employés (3 premiers) ===");
        employes.stream().limit(3).forEach(e -> System.out.println(
                "ID=" + e.getId()
                        + ", Prénom=" + e.getPrenom()
                        + ", Nom=" + e.getNom()
                        + ", Email=" + e.getEmail()));

        List<Map<String, Object>> produits = jdbcTemplate.queryForList(
                "SELECT * FROM production.produit LIMIT 3");
        System.out.println("=== Démarrage : produits (3 premiers) ===");
        produits.forEach(System.out::println);

        List<Map<String, Object>> stocks = jdbcTemplate.queryForList(
                "SELECT PRODUIT_ID AS produitId, SUM(QUANTITE) AS stockRestant "
                        + "FROM production.stock "
                        + "GROUP BY PRODUIT_ID "
                        + "ORDER BY PRODUIT_ID "
                        + "LIMIT 3");
        System.out.println("=== Démarrage : stock restant (3 premiers) ===");
        stocks.forEach(System.out::println);
    }
}
