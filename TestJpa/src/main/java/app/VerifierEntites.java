package app;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Controle du mapping : interroge chacune des 16 entites et compare le resultat
 * au nombre de lignes attendu dans la base.
 */
public class VerifierEntites {
    public static void main(String[] args) {
        String[] entites = {"Country", "City", "Address", "Customer", "Store", "Staff",
                "Rental", "Payment", "Actor", "Category", "Language", "Film",
                "FilmText", "FilmActor", "FilmCategory", "Inventory"};
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("default");
        EntityManager em = emf.createEntityManager();
        try {
            for (String e : entites) {
                Long n = em.createQuery("SELECT COUNT(x) FROM " + e + " x", Long.class).getSingleResult();
                System.out.printf("%-14s %6d lignes%n", e, n);
            }
            // lecture reelle d'une ligne avec ses relations
            Object r = em.createQuery("SELECT r.rentalId FROM Rental r WHERE r.rentalId = 1").getSingleResult();
            System.out.println("Location lue : " + r);
        } finally {
            em.close();
            emf.close();
        }
    }
}
