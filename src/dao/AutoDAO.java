package dao;

import conexion.ConexionMySQL;
import modelo.Auto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AutoDAO {
    
    // Crear un nuevo auto
    public boolean crearAuto(Auto auto) {
        String sql = "INSERT INTO autos (marca, modelo, año, precio, color) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexionMySQL.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, auto.getMarca());
            pstmt.setString(2, auto.getModelo());
            pstmt.setInt(3, auto.getAño());
            pstmt.setDouble(4, auto.getPrecio());
            pstmt.setString(5, auto.getColor());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al crear auto: " + e.getMessage());
            return false;
        }
    }
    
    // Obtener todos los autos
    public List<Auto> obtenerTodosAutos() {
        List<Auto> autos = new ArrayList<>();
        String sql = "SELECT * FROM autos WHERE disponible = true";
        
        try (Connection conn = ConexionMySQL.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Auto auto = new Auto();
                auto.setId(rs.getInt("id"));
                auto.setMarca(rs.getString("marca"));
                auto.setModelo(rs.getString("modelo"));
                auto.setAño(rs.getInt("año"));
                auto.setPrecio(rs.getDouble("precio"));
                auto.setColor(rs.getString("color"));
                auto.setDisponible(rs.getBoolean("disponible"));
                
                autos.add(auto);
            }
            
        } catch (SQLException e) {
            System.out.println("Error al obtener autos: " + e.getMessage());
        }
        
        return autos;
    }
    
    // Actualizar auto
    public boolean actualizarAuto(Auto auto) {
        String sql = "UPDATE autos SET marca=?, modelo=?, año=?, precio=?, color=? WHERE id=?";
        
        try (Connection conn = ConexionMySQL.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, auto.getMarca());
            pstmt.setString(2, auto.getModelo());
            pstmt.setInt(3, auto.getAño());
            pstmt.setDouble(4, auto.getPrecio());
            pstmt.setString(5, auto.getColor());
            pstmt.setInt(6, auto.getId());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al actualizar auto: " + e.getMessage());
            return false;
        }
    }
    
    // Eliminar auto (marcar como no disponible)
    public boolean eliminarAuto(int id) {
        String sql = "UPDATE autos SET disponible = false WHERE id = ?";
        
        try (Connection conn = ConexionMySQL.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al eliminar auto: " + e.getMessage());
            return false;
        }
    }
    
    // Buscar autos por marca
    public List<Auto> buscarPorMarca(String marca) {
        List<Auto> autos = new ArrayList<>();
        String sql = "SELECT * FROM autos WHERE marca LIKE ? AND disponible = true";
        
        try (Connection conn = ConexionMySQL.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "%" + marca + "%");
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Auto auto = new Auto();
                auto.setId(rs.getInt("id"));
                auto.setMarca(rs.getString("marca"));
                auto.setModelo(rs.getString("modelo"));
                auto.setAño(rs.getInt("año"));
                auto.setPrecio(rs.getDouble("precio"));
                auto.setColor(rs.getString("color"));
                
                autos.add(auto);
            }
            
        } catch (SQLException e) {
            System.out.println("Error al buscar autos: " + e.getMessage());
        }
        
        return autos;
    }
}