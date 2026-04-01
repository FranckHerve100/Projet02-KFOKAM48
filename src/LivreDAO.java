package src;
import java.sql.*;
import java.util.ArrayList;

public class LivreDAO {
    // Ajouter un livre [cite: 171]
    public void ajouterLivre(Livre livre) {
        String query = "INSERT INTO livre (titre, auteur, categorie, nombre_exemplaires) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, livre.getTitre());
            pstmt.setString(2, livre.getAuteur());
            pstmt.setString(3, livre.getCategorie());
            pstmt.setInt(4, livre.getNombreExemplaires());
            pstmt.executeUpdate();
            System.out.println("Livre ajouté avec succès.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Afficher tous les livres disponibles [cite: 173]
    public ArrayList<Livre> listerLivres() {
        ArrayList<Livre> livres = new ArrayList<>(); // Utilisation de collections [cite: 202]
        String query = "SELECT * FROM livre";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                Livre l = new Livre(rs.getInt("id"), rs.getString("titre"), rs.getString("auteur"), rs.getString("categorie"), rs.getInt("nombre_exemplaires"));
                livres.add(l);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return livres;
    }
}