package org.example;

import org.example.entities.*;
import org.example.service.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

        CategorieService cs = new CategorieService();
        ProduitService ps = new ProduitService();
        CommandeService coms = new CommandeService();
        LigneCommandeProduitService ls = new LigneCommandeProduitService();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        System.out.println("=== ORDER TEST RUN ===");

        // Step 1: Create a category used by the sample products.
        Categorie c = new Categorie("TECH", "Technology");
        cs.create(c);

        // Step 2: Create a couple of products for the demo.
        Produit p1 = new Produit("Dell", 10000, c);
        Produit p2 = new Produit("Asus", 9000, c);

        ps.create(p1);
        ps.create(p2);

        // Step 3: Create an order with a specific date.
        Commande cmd = new Commande();
        cmd.setDate(sdf.parse("2023-06-15"));
        coms.create(cmd);

        // Step 4: Create order lines that link products to the order.
        LigneCommandeProduit l1 = new LigneCommandeProduit(2, p1, cmd);
        LigneCommandeProduit l2 = new LigneCommandeProduit(1, p2, cmd);

        ls.create(l1);
        ls.create(l2);

        // Step 5: Test findBetweenDates with a wide date window.
        System.out.println("\n--- Items ordered between 2020 and 2025 ---");

        List<Produit> produits =
                ps.findBetweenDates(
                        sdf.parse("2020-01-01"),
                        sdf.parse("2025-01-01")
                );

        for (Produit p : produits) {
            System.out.println("Product: " + p.getReference());
        }

        System.out.println("\n=========== END OF TEST ===========");
    }
}
