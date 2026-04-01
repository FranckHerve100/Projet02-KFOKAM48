package src;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class EmpruntDAO {
    // Enregistrer un emprunt [cite: 183]
    public void enregistrerEmprunt(int membreId, int livreId, int joursDuree) {
        String checkStock = "SELECT nombre_exemplaires FROM livre WHERE id = ?";
        String updateStock = "UPDATE livre SET nombre_exemplaires = nombre_exemplaires - 1 WHERE id = ?";
        String insertEmprunt = "INSERT INTO emprunt (membre_id, livre_id, date_emprunt, date_retour_prevue) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false); // Utilisation de transaction

            // Vérifier si le livre est disponible
            try (PreparedStatement pstStock = conn.prepareStatement(checkStock)) {
                pstStock.setInt(1, livreId);
                ResultSet rs = pstStock.executeQuery();
                if (rs.next() && rs.getInt("nombre_exemplaires") > 0) {

                    // 1. Créer l'emprunt
                    try (PreparedStatement pstEmp = conn.prepareStatement(insertEmprunt)) {
                        LocalDate aujourdhui = LocalDate.now();
                        pstEmp.setInt(1, membreId);
                        pstEmp.setInt(2, livreId);
                        pstEmp.setDate(3, Date.valueOf(aujourdhui));
                        pstEmp.setDate(4, Date.valueOf(aujourdhui.plusDays(joursDuree)));
                        pstEmp.executeUpdate();
                    }

                    // 2. Mettre à jour le stock
                    try (PreparedStatement pstUpd = conn.prepareStatement(updateStock)) {
                        pstUpd.setInt(1, livreId);
                        pstUpd.executeUpdate();
                    }

                    conn.commit();
                    System.out.println("Emprunt enregistré avec succès.");
                } else {
                    System.out.println("Erreur : Plus d'exemplaires disponibles.");
                }
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Gérer le retour d'un livre et calculer la pénalité [cite: 184, 185, 192]
    public void retournerLivre(int idEmprunt) {
        String selectQuery = "SELECT * FROM emprunt WHERE id_emprunt = ?";
        String updateEmprunt = "UPDATE emprunt SET date_retour_effective = ? WHERE id_emprunt = ?";
        String updateStock = "UPDATE livre SET nombre_exemplaires = nombre_exemplaires + 1 WHERE id = ?";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement pstSel = conn.prepareStatement(selectQuery)) {
                pstSel.setInt(1, idEmprunt);
                ResultSet rs = pstSel.executeQuery();

                if (rs.next()) {
                    LocalDate datePrevue = rs.getDate("date_retour_prevue").toLocalDate();
                    LocalDate aujourdhui = LocalDate.now();
                    int livreId = rs.getInt("livre_id");

                    // Calcul de la pénalité (100 F CFA / jour) [cite: 193]
                    Emprunt temp = new Emprunt(idEmprunt, rs.getInt("membre_id"), livreId, rs.getDate("date_emprunt").toLocalDate(), datePrevue);
                    temp.setDateRetourEffective(aujourdhui);
                    long penalite = temp.calculerPenalite();

                    if (penalite > 0) {
                        System.out.println("Attention : Retard détecté. Pénalité à payer : " + penalite + " F CFA."); [cite: 193]
                    }

                    // Mise à jour de l'emprunt et du stock
                    PreparedStatement pstUpdEmp = conn.prepareStatement(updateEmprunt);
                    pstUpdEmp.setDate(1, Date.valueOf(aujourdhui));
                    pstUpdEmp.setInt(2, idEmprunt);
                    pstUpdEmp.executeUpdate();

                    PreparedStatement pstStock = conn.prepareStatement(updateStock);
                    pstStock.setInt(1, livreId);
                    pstStock.executeUpdate();

                    conn.commit();
                    System.out.println("Retour validé.");
                }
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}