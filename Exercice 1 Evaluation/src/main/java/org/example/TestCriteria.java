package org.example;

import org.example.entities.Produit;
import org.example.service.ProduitService;

import java.util.List;

public class TestCriteria {
    public static void main(String[] args) {
        ProduitService ps = new ProduitService();
        // Run a simple criteria-based lookup by product name.
        List<Produit> list = ps.findByNomCriteria("Dell");

        for (Produit p : list) {
            // Print a short line for each match.
            System.out.println("ID: " + p.getId() + " | Ref: " + p.getReference());
        }

    }
}
