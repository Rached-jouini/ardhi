package services;

import models.Utilisateur;
import utils.MyDataBase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurService implements ardhi<Utilisateur> {

    private final Connection connection;

    public UtilisateurService() {
        this.connection = MyDataBase.getInstance().getConnection();
    }

    @Override
    public void add(Utilisateur utilisateur) throws SQLException {
        String sql = "INSERT INTO utilisateur (nom, prenom, email, mot_de_passe, telephone, date_inscription, statut, id_role) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, utilisateur.getNom());
            statement.setString(2, utilisateur.getPrenom());
            statement.setString(3, utilisateur.getEmail());
            statement.setString(4, utilisateur.getMotDePasse());
            statement.setString(5, utilisateur.getTelephone());
            statement.setTimestamp(6, utilisateur.getDateInscription());
            statement.setString(7, utilisateur.getStatut());
            statement.setInt(8, utilisateur.getIdRole());

            int rows = statement.executeUpdate();
            if (rows == 0) {
                throw new SQLException("Aucune ligne inseree.");
            }

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    utilisateur.setId(generatedKeys.getInt(1));
                }
            }
        }
    }

    @Override
    public void update(Utilisateur utilisateur) throws SQLException {
        String sql = "UPDATE utilisateur SET nom = ?, prenom = ?, email = ?, mot_de_passe = ?, telephone = ?, " +
                "date_inscription = ?, statut = ?, id_role = ? WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, utilisateur.getNom());
            statement.setString(2, utilisateur.getPrenom());
            statement.setString(3, utilisateur.getEmail());
            statement.setString(4, utilisateur.getMotDePasse());
            statement.setString(5, utilisateur.getTelephone());
            statement.setTimestamp(6, utilisateur.getDateInscription());
            statement.setString(7, utilisateur.getStatut());
            statement.setInt(8, utilisateur.getIdRole());
            statement.setInt(9, utilisateur.getId());

            int rows = statement.executeUpdate();
            if (rows == 0) {
                throw new SQLException("Aucune ligne modifiee pour l'id " + utilisateur.getId() + ".");
            }
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM utilisateur WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);

            int rows = statement.executeUpdate();
            if (rows == 0) {
                throw new SQLException("Aucune ligne supprimee pour l'id " + id + ".");
            }
        }
    }

    @Override
    public List<Utilisateur> select() throws SQLException {
        String sql = "SELECT id, nom, prenom, email, mot_de_passe, telephone, date_inscription, statut, id_role FROM utilisateur";
        List<Utilisateur> utilisateurs = new ArrayList<>();

        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                utilisateurs.add(mapResultSetToUtilisateur(resultSet));
            }
        }

        return utilisateurs;
    }

    public Utilisateur getById(int id) throws SQLException {
        String sql = "SELECT id, nom, prenom, email, mot_de_passe, telephone, date_inscription, statut, id_role " +
                "FROM utilisateur WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapResultSetToUtilisateur(resultSet);
                }
            }
        }

        return null;
    }

    private Utilisateur mapResultSetToUtilisateur(ResultSet resultSet) throws SQLException {
        return new Utilisateur(
                resultSet.getInt("id"),
                resultSet.getString("nom"),
                resultSet.getString("prenom"),
                resultSet.getString("email"),
                resultSet.getString("mot_de_passe"),
                resultSet.getString("telephone"),
                resultSet.getTimestamp("date_inscription"),
                resultSet.getString("statut"),
                resultSet.getInt("id_role")
        );
    }

}
