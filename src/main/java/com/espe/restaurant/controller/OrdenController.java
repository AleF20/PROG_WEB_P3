package com.espe.restaurant.controller;

import com.espe.restaurant.dao.OrdenDAO;
import com.espe.restaurant.model.Orden;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@WebServlet("/ordenes")
public class OrdenController extends HttpServlet {
    private final OrdenDAO ordenDAO = new OrdenDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action==null || action.isBlank()) action ="list";
        try {

            switch (action){
                case "new" -> showForm(req,resp,new Orden(),"create");
                case "edit" -> showEdit(req,resp);
                case  "delete" -> doDeleteByID(req,resp);
                default -> doList(req,resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        String action = req.getParameter("action");
        if (action==null) action ="";

        try {
            switch (action){
                case "create" -> doCreate(req,resp);
                case "update" -> doUpdate(req,resp);
                default -> resp.sendRedirect(req.getContextPath() + "/ordenes");
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        } catch (ServletException | IllegalArgumentException e) {
            Orden orden = new Orden();
            try {
                orden = parseOrden(req, action.equals("update"));
            } catch (ServletException ignored) {}
            req.setAttribute("orden", orden);
            req.setAttribute("formAction", action);
            req.setAttribute("error", e.getMessage());
            try {
                req.getRequestDispatcher("/WEB-INF/orden-form.jsp").forward(req, resp);
            } catch (ServletException | IOException ex) {
                throw new ServletException(ex);
            }
        }
    }

    private void doList(HttpServletRequest req, HttpServletResponse response) throws SQLException, ServletException, IOException {
        List<Orden> ordenes = ordenDAO.findAll();
        req.setAttribute("ordenes", ordenes);
        req.getRequestDispatcher("/WEB-INF/orden-list.jsp").forward(req,response);
    }

    private void showEdit(HttpServletRequest req, HttpServletResponse response) throws SQLException, IOException, ServletException {
        long id = Long.parseLong(req.getParameter("id"));
        Orden orden = ordenDAO.findById(id);
        if(orden == null){
            response.sendRedirect(req.getContextPath()+"/ordenes");
            return;
        }
        showForm(req, response, orden, "update");
    }

    private void showForm(HttpServletRequest req, HttpServletResponse response, Orden orden, String action) throws ServletException, IOException {
        req.setAttribute("orden", orden);
        req.setAttribute("formAction",action);
        req.getRequestDispatcher("/WEB-INF/orden-form.jsp").forward(req,response);
    }

    private void doCreate(HttpServletRequest req, HttpServletResponse response) throws SQLException, ServletException, IOException {
        Orden orden = parseOrden(req, false);
        try {
            ordenDAO.create(orden);
            response.sendRedirect(req.getContextPath()+"/ordenes");
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }

    private void doUpdate(HttpServletRequest req, HttpServletResponse response) throws SQLException, ServletException, IOException {
        Orden orden = parseOrden(req, true);
        try {
            ordenDAO.update(orden);
            response.sendRedirect(req.getContextPath()+"/ordenes");
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }
    private void doDeleteByID(HttpServletRequest req, HttpServletResponse response) throws SQLException, ServletException, IOException {
        long id = Long.parseLong(req.getParameter("id"));
        ordenDAO.delete(id);
        response.sendRedirect(req.getContextPath()+"/ordenes");
    }
    private Orden parseOrden(HttpServletRequest req, boolean withId) throws ServletException {
        try{
            String fechaHoraStr = req.getParameter("fechaHora");
            String totalStr = req.getParameter("total");
            String idMeseroStr = req.getParameter("id_mesero");
            String idMesaStr = req.getParameter("id_mesa");
            if (fechaHoraStr == null || fechaHoraStr.isBlank()) throw new ServletException("Ingresar fecha y hora de la orden");
            if (totalStr == null || totalStr.isBlank()) throw new ServletException("Ingresar el valor total de la orden");
            if (idMeseroStr == null || idMeseroStr.isBlank()) throw new ServletException("Ingresar el id del mesero");
            if (idMesaStr == null || idMesaStr.isBlank()) throw new ServletException("Ingresar el id de la mesa");

            LocalDateTime fechaHora = LocalDateTime.parse(fechaHoraStr);
            BigDecimal total = new BigDecimal(totalStr);
            Long idMesero = Long.parseLong(idMeseroStr);
            Long idMesa = Long.parseLong(idMesaStr);
            if (total.compareTo(BigDecimal.ZERO)<0) throw new ServletException("Total debe ser mayor a 0");


            Orden orden = new Orden(null, fechaHora, total, idMesero, idMesa);
            if(withId) orden.setIdOrden(Long.parseLong(req.getParameter("id_orden")));
            return orden;
        }catch (NumberFormatException | ServletException ex){
            throw new ServletException("Datos invalidos",ex);
        }
    }
}
