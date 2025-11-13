package dao;

import model.Tarefa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TarefaDAO {

    public static void adicionarTarefa(Tarefa tarefa) {
        String sql = "INSERT INTO tarefas (usuario_id, titulo, descricao, data_tarefa) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, tarefa.getUsuarioId());
            stmt.setString(2, tarefa.getTitulo());
            stmt.setString(3, tarefa.getDescricao());
            stmt.setDate(4, tarefa.getDataTarefa());
            stmt.executeUpdate();

            System.out.println("Tarefa adicionada com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao adicionar tarefa: " + e.getMessage());
        }
    }

    public static List<Tarefa> listarTarefas(int usuarioId) {
        List<Tarefa> lista = new ArrayList<>();
        String sql = "SELECT * FROM tarefas WHERE usuario_id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, usuarioId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Tarefa t = new Tarefa(
                        rs.getInt("id"),
                        rs.getInt("usuario_id"),
                        rs.getString("titulo"),
                        rs.getString("descricao"),
                        rs.getDate("data_tarefa")
                );
                lista.add(t);
            }

            rs.close();

        } catch (SQLException e) {
            System.out.println("Erro ao listar tarefas: " + e.getMessage());
        }

        return lista;
    }
}
