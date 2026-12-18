package app;

import entities.Actor;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class ListActeur {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("default");
        EntityManager em = emf.createEntityManager();
        try {
            List<Actor> acteurs = em.createQuery(
                    "SELECT a FROM Actor a ORDER BY a.actorId", Actor.class).getResultList();
            System.out.println("=== Liste des acteurs (" + acteurs.size() + ") ===");
            for (Actor a : acteurs) {
                System.out.printf("%3d  %s %s%n", a.getActorId(), a.getFirstName(), a.getLastName());
            }
        } finally {
            em.close();
            emf.close();
        }
    }
}
