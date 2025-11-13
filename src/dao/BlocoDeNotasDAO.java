package dao;

import java.sql.*;

public class BlocoDeNotasDAO {

    public static void salvarBloco(int usuarioId, String texto) {
        Connection conn = Conexao.conectar();
        if (conn == null) return;

        try {
            // Verifica se o usuário já tem um bloco de notas
            String check = "SELECT * FROM bloco_notas WHERE usuario_id = ?";
            PreparedStatement checkStmt = conn.prepareStatement(check);
            checkStmt.setInt(1, usuarioId);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                // Atualiza o bloco existente
                String update = "UPDATE bloco_notas SET texto = ? WHERE usuario_id = ?";
                PreparedStatement stmt = conn.prepareStatement(update);
                stmt.setString(1, texto);
                stmt.setInt(2, usuarioId);
                stmt.executeUpdate();
                stmt.close();
                System.out.println("Bloco de notas atualizado com sucesso!");
            } else {
                // Cria um novo bloco de notas
                String insert = "INSERT INTO bloco_notas (usuario_id, texto) VALUES (?, ?)";
                PreparedStatement stmt = conn.prepareStatement(insert);
                stmt.setInt(1, usuarioId);
                stmt.setString(2, texto);
                stmt.executeUpdate();
                stmt.close();
                System.out.println("Bloco de notas criado com sucesso!");
            }

            rs.close();
            checkStmt.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Erro ao salvar bloco de notas: " + e.getMessage());
        }
    }

    public static String carregarBloco(int usuarioId) {
        Connection conn = Conexao.conectar();
        if (conn == null) return "";

        try {
            String sql = "SELECT texto FROM bloco_notas WHERE usuario_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, usuarioId);
            ResultSet rs = stmt.executeQuery();

            String texto = "";
            if (rs.next()) {
                texto = rs.getString("texto");
            }

            rs.close();
            stmt.close();
            conn.close();
            return texto;
        } catch (SQLException e) {
            System.out.println("Erro ao carregar bloco de notas: " + e.getMessage());
            return "";
        }
    }
}
