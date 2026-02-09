package com.espe.restaurant.dao;

import com.espe.restaurant.model.Mesa;
import com.espe.restaurant.utils.Db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MesaDAO {
    public List<Mesa> findAll(){
        String sql= "select id_mesa,numero,capacidad, ubicacion, estado from mesa order by id_mesa DESC;";
        List<Mesa> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps= null;
        ResultSet rs= null;
        try {
            conn = Db.getConnection();
            ps= conn.prepareStatement(sql);
            rs= ps.executeQuery();
            while (rs.next()){
                Mesa mesaTemp = new Mesa();
                mesaTemp.setIdMesa(rs.getLong("id_mesa"));
                mesaTemp.setNumero(rs.getInt("numero"));
                mesaTemp.setCapacidad(rs.getInt("capacidad"));
                mesaTemp.setUbicacion(rs.getString("ubicacion"));
                mesaTemp.setEstado(rs.getString("estado"));
                list.add(mesaTemp);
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
    public Mesa findById(long id){
        String sql = "select id_mesa, numero, capacidad, ubicacion, estado from mesa where id_mesa = ?;";
        Connection conn = null;
        PreparedStatement ps= null;
        ResultSet rs= null;
        try {
            conn = Db.getConnection();
            ps= conn.prepareStatement(sql);
            ps.setLong(1,id);
            rs= ps.executeQuery();
            if(!rs.next()) return null;
            return new Mesa(rs.getLong("id_mesa"), rs.getInt("numero"), rs.getInt("capacidad"), rs.getString("ubicacion"), rs.getString("estado"));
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
    public long create(Mesa mesa){
        if(existByNumero(mesa.getNumero())){
            throw new IllegalArgumentException("El numero de mesa ya existe");
        }
        String sql = "insert into mesa(numero, capacidad, ubicacion, estado) values (?,?,?,?);";
        Connection conn = null;
        PreparedStatement ps= null;
        ResultSet rs= null;
        try{
            conn = Db.getConnection();
            ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1,mesa.getNumero());
            ps.setInt(2, mesa.getCapacidad());
            ps.setString(3,mesa.getUbicacion());
            ps.setString(4,mesa.getEstado());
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
    public boolean update(Mesa mesa){
        if(existByNumeroForUpdate(mesa.getNumero(), mesa.getIdMesa())){
            throw new IllegalArgumentException("El numero de mesa ya esta en uso");
        }
        String sql = "update mesa set numero = ?, capacidad = ?, ubicacion=?,estado = ? where id_mesa = ?; ";
        Connection conn = null;
        PreparedStatement ps= null;
        try {
            conn = Db.getConnection();
            ps = conn.prepareStatement(sql);

            ps.setInt(1,mesa.getNumero());
            ps.setInt(2, mesa.getCapacidad());
            ps.setString(3,mesa.getUbicacion());
            ps.setString(4,mesa.getEstado());
            ps.setLong(5, mesa.getIdMesa());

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
        String sql = "delete from mesa where id_mesa = ?;";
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

    public boolean existByNumero(int numero) {
        String sql = "select count(*) from mesa where numero=?;";
        try(  Connection conn = Db.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ){
            ps.setInt(1, numero);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1) > 0;
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    public boolean existByNumeroForUpdate(int numero, long idMesa) {
        String sql = "select count(*) from mesa where numero=? and id_mesa <> ?;";
        try(  Connection conn = Db.getConnection();
              PreparedStatement ps = conn.prepareStatement(sql);
        ){
            ps.setInt(1, numero);
            ps.setLong(2, idMesa);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1) > 0;
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
}


