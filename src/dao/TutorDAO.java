package dao;

import factory.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Tutor;

public class TutorDAO {

    public List<Tutor> listarTodos() throws SQLException {
        String sql = "SELECT id_tutor, nome, telefone, endereco FROM tb_tutor ORDER BY nome";
        List<Tutor> tutores = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                tutores.add(new Tutor(
                        rs.getInt("id_tutor"),
                        rs.getString("nome"),
                        rs.getString("telefone"),
                        rs.getString("endereco")));
            }
        }

        return tutores;
    }
}
