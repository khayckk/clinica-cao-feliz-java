package src.dao;

import factory.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Pet;

public class PetDAO {

    // 1. CREATE (Inserir novo Pet no banco)
    public void salvar(Pet pet) {
        String sql = "INSERT INTO tb_pet (nome, especie, idade, id_tutor) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, pet.getNome());
            stmt.setString(2, pet.getEspecie());
            stmt.setInt(3, pet.getIdade());
            stmt.setInt(4, pet.getIdTutor());

            stmt.executeUpdate();
            System.out.println("Pet cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar pet: " + e.getMessage());
        }
    }

    // 2. READ (Listar todos os Pets do banco)
    public List<Pet> listarTodos() {
        String sql = "SELECT * FROM tb_pet";
        List<Pet> listaPets = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Pet pet = new Pet();
                pet.setId(rs.getInt("id_pet"));
                pet.setNome(rs.getString("nome"));
                pet.setEspecie(rs.getString("especie"));
                pet.setIdade(rs.getInt("idade"));
                pet.setIdTutor(rs.getInt("id_tutor"));

                listaPets.add(pet);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar pets: " + e.getMessage());
        }

        return listaPets;
    }
}