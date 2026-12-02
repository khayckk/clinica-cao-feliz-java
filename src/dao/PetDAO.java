package dao;

import factory.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Pet;

public class PetDAO {

    // 1. CREATE (Inserir novo Pet no banco)
    public int salvar(Pet pet) throws SQLException {
        String sql = "INSERT INTO tb_pet (nome, especie, raca, idade, id_tutor) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, pet.getNome());
            stmt.setString(2, pet.getEspecie());
            stmt.setString(3, pet.getRaca() == null || pet.getRaca().isBlank() ? "SRD" : pet.getRaca());
            stmt.setInt(4, pet.getIdade());
            stmt.setInt(5, pet.getIdTutor());

            stmt.executeUpdate();

            try (ResultSet chaves = stmt.getGeneratedKeys()) {
                if (chaves.next()) {
                    return chaves.getInt(1);
                }
            }

            return -1;
        } catch (SQLException e) {
            throw new SQLException(traduzirErro(e), e);
        }
    }

    // 2. READ (Listar todos os Pets do banco)
    public List<Pet> listarTodos() throws SQLException {
        String sql = "SELECT id_pet, nome, especie, raca, idade, id_tutor FROM tb_pet ORDER BY id_pet";
        List<Pet> listaPets = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Pet pet = new Pet();
                pet.setId(rs.getInt("id_pet"));
                pet.setNome(rs.getString("nome"));
                pet.setEspecie(rs.getString("especie"));
                pet.setRaca(rs.getString("raca"));
                pet.setIdade(rs.getInt("idade"));
                pet.setIdTutor(rs.getInt("id_tutor"));

                listaPets.add(pet);
            }
        } catch (SQLException e) {
            throw new SQLException(traduzirErro(e), e);
        }

        return listaPets;
    }

    private String traduzirErro(SQLException e) {
        if ("23000".equals(e.getSQLState())) {
            return "Tutor com esse ID não existe. Use um ID de tutor válido (veja a lista de tutores).";
        }
        return e.getMessage();
    }
}
