package com.espe.restaurant.main;

import com.espe.restaurant.dao.MesaDAO;
import com.espe.restaurant.dao.MeseroDAO;
import com.espe.restaurant.dao.OrdenDAO;
import com.espe.restaurant.model.Mesa;
import com.espe.restaurant.model.Mesero;
import com.espe.restaurant.model.Orden;
import com.espe.restaurant.utils.Db;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class main {
    public static void main(String[] args){
        System.out.println("Probando conexión a la base de datos...");

        try {
            Connection con = Db.getConnection();

            if (con != null) {
                System.out.println(" Conexión realizada con éxito");
                Db.closeConnection(con);
            } else {
                System.out.println("Fallo en la conexión");
            }

        } catch (SQLException e) {
            System.out.println(" Error al conectar con la base de datos");
            e.printStackTrace();
        }
        MeseroDAO meseroDAO = new MeseroDAO();
        try {
            System.out.println("====== LISTA DE MESEROS ======");
            List<Mesero> meseros = meseroDAO.findAll();
            for (Mesero m : meseros) {
                System.out.println(m.getIdMesero() + " - " + m.getNombres());
            }

            System.out.println("------ BUSCAR MESERO POR ID ------");
            Mesero mesero = meseroDAO.findById(1);
            if (mesero == null) {
                System.out.println("Mesero no encontrado");
            } else {
                System.out.println("Mesero: " + mesero.getNombres());
            }


            System.out.println("------ NUEVO MESERO ------");
            Mesero nuevo = new Mesero();
            nuevo.setNombres("Jean");
            nuevo.setApellidos("Perez");
            nuevo.setCedula("1754852273");
            nuevo.setTelefono("0999999999");
            nuevo.setTurno("Vespertino");
            nuevo.setEstado("ACTIVO");
            System.out.println("ID generado: " + meseroDAO.create(nuevo));


            System.out.println("------ ACTUALIZAR MESERO ------");
            Mesero m2 = new Mesero();
            m2.setIdMesero(1L);
            m2.setNombres("Nombre Actualizado");
            m2.setApellidos("Apellido Actualizado");
            m2.setTelefono("0888888888");
            m2.setTurno("Nocturno");
            m2.setEstado("ACTIVO");

            boolean actualizado = meseroDAO.update(m2);
            System.out.println(actualizado ? "Mesero actualizado" : "No se pudo actualizar");

            boolean eliminado = meseroDAO.delete(10);
            System.out.println(eliminado ? "Mesero eliminado" : "ID no existe");

        } catch (Exception e) {
            System.out.println("Error MeseroDAO");
        }

        /* ======================
           PROBAR MESA DAO
           ====================== */
        MesaDAO mesaDAO = new MesaDAO();

        try {
            System.out.println("\n====== LISTA DE MESAS ======");
            List<Mesa> mesas = mesaDAO.findAll();
            for (Mesa m : mesas) {
                System.out.println("Mesa " + m.getNumero() + " - Capacidad: " + m.getCapacidad());
            }

            System.out.println("------ BUSCAR MESA POR ID ------");
            Mesa mesa = mesaDAO.findById(1);
            if (mesa == null) {
                System.out.println("Mesa no encontrada");
            } else {
                System.out.println("Mesa número: " + mesa.getNumero());
            }


            System.out.println("------ NUEVA MESA ------");
            Mesa nueva = new Mesa();
            nueva.setNumero(12);
            nueva.setCapacidad(8);
            nueva.setEstado("LIBRE");
            nueva.setUbicacion("Terraza");
            System.out.println("ID generado: " + mesaDAO.create(nueva));


            System.out.println("------ ACTUALIZAR MESA ------");
            Mesa m2 = new Mesa();
            m2.setIdMesa(1L);
            m2.setNumero(1);
            m2.setCapacidad(6);
            m2.setUbicacion("Interior");
            m2.setEstado("OCUPADA");

            boolean actualizado = mesaDAO.update(m2);
            System.out.println(actualizado ? "Mesa actualizada" : "No se pudo actualizar");

            boolean eliminado = mesaDAO.delete(8);
            System.out.println(eliminado ? "Mesa eliminada" : "ID no existe");

        } catch (Exception e) {
            System.out.println("Error MesaDAO");
        }

        /* ======================
           PROBAR ORDEN DAO
           ====================== */
        OrdenDAO ordenDAO = new OrdenDAO();

        try {
            System.out.println("\n====== LISTA DE ORDENES ======");
            List<Orden> ordenes = ordenDAO.findAll();
            for (Orden o : ordenes) {
                System.out.println("Orden #" + o.getIdOrden()+ " Total: $" + o.getTotal());
            }

            System.out.println("------ BUSCAR ORDEN POR ID ------");
            Orden orden = ordenDAO.findById(1);
            if (orden == null) {
                System.out.println("Orden no encontrada");
            } else {
                System.out.println("Total orden: $" + orden.getTotal());
            }


            System.out.println("------ NUEVA ORDEN ------");
            Orden nueva = new Orden();
            nueva.setFechaHora(LocalDateTime.now());
            nueva.setTotal(new BigDecimal("15.50"));
            nueva.setIdMesero(1L);
            nueva.setIdMesa(2L);
            System.out.println("ID generado: " + ordenDAO.create(nueva));


            System.out.println("------ ACTUALIZAR ORDEN ------");
            Orden o2 = new Orden();
            o2.setIdOrden(1L);
            o2.setFechaHora(LocalDateTime.now());
            o2.setTotal(new BigDecimal("20.00"));
            o2.setIdMesero(1L);
            o2.setIdMesa(1L);

            boolean actualizado = ordenDAO.update(o2);
            System.out.println(actualizado ? "Orden actualizada" : "No se pudo actualizar");

            boolean eliminado = ordenDAO.delete(12);
            System.out.println(eliminado ? "Orden eliminada" : "ID no existe");

        } catch (Exception e) {
            System.out.println("Error OrdenDAO");
        }
    }

}
