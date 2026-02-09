package com.espe.restaurant.dao;

import com.espe.restaurant.utils.Db;
import com.espe.restaurant.model.Orden;

import java.sql.*;
import java.util.ArrayList;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrdenDAO {

    public List<Orden> findAll(){
        String sql= "select id_orden, fecha_hora, total, id_mesero, id_mesa from orden order by id_orden DESC;";
        List<Orden> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps= null;
        ResultSet rs= null;
        try {
            conn = Db.getConnection();
            ps= conn.prepareStatement(sql);
            rs= ps.executeQuery();
            while (rs.next()){
                Orden ordenTemp = new Orden();
                ordenTemp.setIdOrden(rs.getLong("id_orden"));
                ordenTemp.setFechaHora(rs.getTimestamp("fecha_hora").toLocalDateTime());
                ordenTemp.setTotal(rs.getBigDecimal("total"));
                ordenTemp.setIdMesero(rs.getLong("id_mesero"));
                ordenTemp.setIdMesa(rs.getLong("id_mesa"));
                list.add(ordenTemp);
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

    public Orden findById(long id){
        String sql = "select id_orden, fecha_hora, total, id_mesero, id_mesa from orden where id_orden = ?;";
        Connection conn = null;
        PreparedStatement ps= null;
        ResultSet rs= null;
        try {
            conn = Db.getConnection();
            ps= conn.prepareStatement(sql);
            ps.setLong(1,id);
            rs= ps.executeQuery();
            if(!rs.next()) return null;
            return new Orden(rs.getLong("id_orden"),rs.getTimestamp("fecha_hora").toLocalDateTime(),rs.getBigDecimal("total"), rs.getLong("id_mesero"), rs.getLong("id_mesa"));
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
    public long create(Orden orden){
        String sql = "insert into orden(fecha_hora, total, id_mesero, id_mesa) values (?,?,?,?);";
        Connection conn = null;
        PreparedStatement ps= null;
        ResultSet rs= null;
        try{
            conn = Db.getConnection();
            ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setTimestamp(1,Timestamp.valueOf(orden.getFechaHora()));
            ps.setBigDecimal(2,orden.getTotal());
            ps.setLong(3,orden.getIdMesero());
            ps.setLong(4,orden.getIdMesa());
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
    public boolean update(Orden orden){
        String sql = "update orden set fecha_hora=?,total=?,id_mesero=?,id_mesa=? where id_orden = ?; ";
        Connection conn = null;
        PreparedStatement ps= null;
        try {
            conn = Db.getConnection();
            ps = conn.prepareStatement(sql);

            ps.setTimestamp(1,Timestamp.valueOf(orden.getFechaHora()));
            ps.setBigDecimal(2,orden.getTotal());
            ps.setLong(3,orden.getIdMesero());
            ps.setLong(4,orden.getIdMesa());
            ps.setLong(5, orden.getIdOrden());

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
        String sql = "delete from orden where id_orden = ?;";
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
}
