package src;

import java.sql.*;
import java.util.ArrayList;

public class MembreDAO {
    // Inscrire un nouveau membre
    public void inscrireMembre(Membre membre) {
        String query = "INSERT INTO membre (nom, prenom, email, adhesion_date) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, membre.getNom());
            pstmt.setString(2, membre.getPrenom());
            pstmt.setString(3, membre.getEmail());
            pstmt.setDate(4, Date.valueOf(membre.getAdhesionDate()));
            pstmt.executeUpdate();
            System.out.println("Membre inscrit avec succès.");
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'inscription : " + e.getMessage());
        }
    }

    // Supprimer un membre
    public void supprimerMembre(int id) {
        String query = "DELETE FROM membre WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0)
                System.out.println("Membre supprimé.");
            else
                System.out.println("Aucun membre trouvé avec cet ID.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Rechercher un membre par nom
    public ArrayList<Membre> rechercherParNom(String nom) {
        ArrayList<Membre> resultats = new ArrayList<>();
        String query = "SELECT * FROM membre WHERE nom ILIKE ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, "%" + nom + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                resultats.add(new Membre(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getDate("adhesion_date").toLocalDate()));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultats;
    }
}