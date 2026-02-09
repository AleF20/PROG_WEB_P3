package com.espe.restaurant.dao;

import com.espe.restaurant.model.Mesero;
import com.espe.restaurant.utils.Db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MeseroDAO {
    public List<Mesero> findAll(){
        String sql= "select id_mesero,nombres,apellidos,cedula,telefono,turno,estado from mesero order by id_mesero DESC;";
        List<Mesero> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps= null;
        ResultSet rs= null;
        try {
            conn = Db.getConnection();
            ps= conn.prepareStatement(sql);
            rs= ps.executeQuery();
            while (rs.next()){
                Mesero meseroTemp = new Mesero();
                meseroTemp.setIdMesero(rs.getLong("id_mesero"));
                meseroTemp.setNombres(rs.getString("nombres"));
                meseroTemp.setApellidos(rs.getString("apellidos"));
                meseroTemp.setCedula(rs.getString("cedula"));
                meseroTemp.setTelefono(rs.getString("telefono"));
                meseroTemp.setTurno(rs.getString("turno"));
                meseroTemp.setEstado(rs.getString("estado"));
                list.add(meseroTemp);
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                Db.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public Mesero findById(long id){
        String sql = "select id_mesero,nombres,apellidos,cedula,telefono,turno,estado  from mesero where id_mesero = ?;";
        Connection conn = null;
        PreparedStatement ps= null;
        ResultSet rs= null;
        try {
            conn = Db.getConnection();
            ps= conn.prepareStatement(sql);
            ps.setLong(1,id);
            rs= ps.executeQuery();
            if(!rs.next()) return null;
            return new Mesero(rs.getLong("id_mesero"), rs.getString("nombres"),rs.getString("apellidos"),rs.getString("cedula"),rs.getString("telefono"),rs.getString("turno"),rs.getString("estado"));
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                Db.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    public long create(Mesero mesero){

        if(existByCedula(mesero.getCedula())){
            throw new IllegalArgumentException("La cedula ya etsa registrada");
        }
        if (existByTelefono(mesero.getTelefono())){
            throw new IllegalArgumentException("El telefono ya esta registrado");
        }
        String sql = "insert into mesero(nombres,apellidos,cedula,telefono,turno,estado) values (?,?,?,?,?,?);";
        Connection conn = null;
        PreparedStatement ps= null;
        ResultSet rs= null;
        try{
            conn = Db.getConnection();
            ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1,mesero.getNombres());
            ps.setString(2,mesero.getApellidos());
            ps.setString(3,mesero.getCedula());
            ps.setString(4,mesero.getTelefono());
            ps.setString(5,mesero.getTurno());
            ps.setString(6,mesero.getEstado());
            ps.executeUpdate();
            rs = ps.getGeneratedKeys();
            if(rs.next())
                return rs.getLong(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                Db.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return 0;
    }
    public boolean update(Mesero mesero){
        if(existByCedulaForUpdate(mesero.getCedula(), mesero.getIdMesero())){
            throw new IllegalArgumentException("La cedula ya esta registrada");
        }
        if (existByTelefonoForUpdate(mesero.getTelefono(), mesero.getIdMesero())){
            throw new IllegalArgumentException("El telefono ya esta registrado");
        }
        String sql = "update mesero set nombres=?, apellidos=?,cedula=?, telefono=?,turno=?, estado=? where id_mesero = ?; ";
        Connection conn = null;
        PreparedStatement ps= null;
        try {
            conn = Db.getConnection();
            ps = conn.prepareStatement(sql);

            ps.setString(1,mesero.getNombres());
            ps.setString(2,mesero.getApellidos());
            ps.setString(3,mesero.getCedula());
            ps.setString(4,mesero.getTelefono());
            ps.setString(5,mesero.getTurno());
            ps.setString(6,mesero.getEstado());
            ps.setLong(7, mesero.getIdMesero());

            return ps.executeUpdate()==1;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            try {
                if (ps != null) ps.close();
                Db.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    public boolean delete(long id){
        String sql = "delete from mesero where id_mesero = ?;";
        Connection conn = null;
        PreparedStatement ps= null;
        try{
            conn = Db.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setLong(1,id);
            return ps.executeUpdate()==1;
        }catch(SQLException e){
            throw new RuntimeException(e);
        }finally {
            try {
                if (ps != null) ps.close();
                Db.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean existByCedula(String cedula) {
        String sql = "select count(*) from mesero where cedula=?;";
        try{  Connection conn = Db.getConnection();
              PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, cedula);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1) > 0;
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
    public boolean existByCedulaForUpdate(String cedula, long idMesero) {
        String sql = "select count(*) from mesero where cedula=? and id_mesero <> ?;";
        try{  Connection conn = Db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, cedula);
            ps.setLong(2,idMesero);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1) > 0;
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }


    public boolean existByTelefono(String telefono) {
        String sql = "select count(*) from mesero where telefono=?;";
        Connection conn;
        PreparedStatement ps;
        try{
            conn = Db.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, telefono);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1) > 0;
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    public boolean existByTelefonoForUpdate(String telefono, long idMesero) {
        String sql = "select count(*) from mesero where telefono=? and id_mesero <> ?;";
        Connection conn;
        PreparedStatement ps;
        try{
            conn = Db.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, telefono);
            ps.setLong(2,idMesero);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1) > 0;
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
}
