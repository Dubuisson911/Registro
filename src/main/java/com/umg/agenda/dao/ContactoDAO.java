package com.umg.agenda.dao;

import com.umg.agenda.model.Contacto;
import com.umg.agenda.db.DB;   // usa tu clase de conexión
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContactoDAO {

    public int insertar(String nombre, String telefono,
                        String direccion, String sangre, String alergias) throws Exception {
        final String sql = "INSERT INTO dbo.Contactos (nombre, telefono, direccion, sangre, alergias) " +
                           "VALUES (?,?,?,?,?)";
        try (Connection cn = DB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, telefono);
            ps.setString(3, direccion);
            ps.setString(4, sangre);
            ps.setString(5, alergias);
            return ps.executeUpdate();
        }
    }

    public List<Contacto> listar() throws Exception {
        final String sql = "SELECT id, nombre, telefono, direccion, sangre, alergias " +
                           "FROM dbo.Contactos ORDER BY id DESC";
        List<Contacto> out = new ArrayList<>();
        try (Connection cn = DB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                out.add(new Contacto(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("telefono"),
                    rs.getString("direccion"),
                    rs.getString("sangre"),
                    rs.getString("alergias")
                ));
            }
        }
        return out;
    }

    public Contacto buscarPorId(int id) throws Exception {
        final String sql = "SELECT id, nombre, telefono, direccion, sangre, alergias " +
                           "FROM dbo.Contactos WHERE id = ?";
        try (Connection cn = DB.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Contacto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("direccion"),
                        rs.getString("sangre"),
                        rs.getString("alergias")
                    );
                }
            }
        }
        return null;
    }
}
