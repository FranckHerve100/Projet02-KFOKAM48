package src;
import java.time.LocalDate;

public class Membre extends Personne { // Héritage 
    private String email;
    private LocalDate adhesionDate;

    public Membre(int id, String nom, String prenom, String email, LocalDate adhesionDate) {
        super(id, nom, prenom);
        this.email = email;
        this.adhesionDate = adhesionDate;
    }

    public String getEmail() { return email; }
    public LocalDate getAdhesionDate() { return adhesionDate; }

    @Override
    public void afficherDetails() { // Polymorphisme [cite: 199]
        System.out.println("Membre [" + id + "] : " + nom + " " + prenom + " | Email : " + email + " | Inscrit le : " + adhesionDate);
    }
}