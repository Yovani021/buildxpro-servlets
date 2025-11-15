package com.buildxpro.dao;

import com.buildxpro.model.Usuario;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class UsuarioDAO {
    private final JdbcTemplate jdbc;

    public UsuarioDAO(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Usuario> rowMapper = (rs, rowNum) ->
        new Usuario(rs.getInt("id_usuario"),
                    rs.getString("nombre"),
                    rs.getString("correo"),
                    rs.getString("usuario"));

    public List<Usuario> listar() {
        String sql = "SELECT id_usuario, nombre, correo, usuario FROM usuarios ORDER BY id_usuario";
        return jdbc.query(sql, rowMapper);
    }

    public int insertar(Usuario u) {
        String sql = "INSERT INTO usuarios (nombre, correo, usuario) VALUES (?, ?, ?)";
        return jdbc.update(sql, u.getNombre(), u.getCorreo(), u.getUsuario());
    }

    public int eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
        return jdbc.update(sql, id);
    }
}
