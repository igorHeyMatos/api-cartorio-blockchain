package api.blockchain.repositorys;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import api.blockchain.dao.ConnectionDB;
import api.blockchain.models.Usuario;

public class UsuarioRepository {
    // Método para salvar um usuário no banco de dados
    public void salvar(Usuario usuario) {
        String verificaSql = "SELECT * FROM usuarios WHERE cpf = ?";
        String sql = "INSERT INTO usuarios (nome, cpf, idade) VALUES (?, ?, ?)";

        try(Connection conn = ConnectionDB.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(verificaSql);
            stmt.setString(1, usuario.getCpf());
            ResultSet rs = stmt.executeQuery();

            if(rs.next()) {
                System.out.println("Usuário já cadastrado");
                return;
            }

            stmt = conn.prepareStatement(sql);
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getCpf());
            stmt.setInt(3, usuario.getIdade());
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Usuario> listarUsuarios() {
        //  Metodo para listar todos os usuários do banco de dados
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try(Connection conn = ConnectionDB.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {

            while(rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setCpf(rs.getString("cpf"));
                usuario.setIdade(rs.getInt("idade"));
                usuarios.add(usuario);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return usuarios;
    }
}