package com.espe.restaurant.controller;

import com.espe.restaurant.dao.MesaDAO;
import com.espe.restaurant.model.Mesa;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/mesas")
public class MesaController extends HttpServlet {
    private final MesaDAO mesaDAO = new MesaDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action==null || action.isBlank()) action ="list";
        try {

            switch (action){
                case "new" -> showForm(req,resp,new Mesa(),"create");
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
                default -> resp.sendRedirect(req.getContextPath() + "/mesas");
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        } catch (ServletException | IllegalArgumentException e) {
            Mesa mesa = new Mesa();
            try {
                mesa = parseMesa(req, action.equals("update"));
            } catch (ServletException ignored) {}
            req.setAttribute("mesa", mesa);
            req.setAttribute("formAction", action);
            req.setAttribute("error", e.getMessage());
            try {
                req.getRequestDispatcher("/WEB-INF/mesa-form.jsp").forward(req, resp);
            } catch (ServletException | IOException ex) {
                throw new ServletException(ex);
            }
        }
    }

    private void doList(HttpServletRequest req, HttpServletResponse response) throws SQLException, ServletException, IOException {
        List<Mesa> mesas = mesaDAO.findAll();
        req.setAttribute("mesas", mesas);
        req.getRequestDispatcher("/WEB-INF/mesa-list.jsp").forward(req,response);
    }

    private void showEdit(HttpServletRequest req, HttpServletResponse response) throws SQLException, IOException, ServletException {
        long id = Long.parseLong(req.getParameter("id"));
        Mesa mesa = mesaDAO.findById(id);
        if(mesa == null){
            response.sendRedirect(req.getContextPath()+"/mesas");
            return;
        }
        showForm(req, response, mesa, "update");
    }

    private void showForm(HttpServletRequest req, HttpServletResponse response, Mesa mesa, String action) throws ServletException, IOException {
        req.setAttribute("mesa", mesa);
        req.setAttribute("formAction",action);
        req.getRequestDispatcher("/WEB-INF/mesa-form.jsp").forward(req,response);
    }

    private void doCreate(HttpServletRequest req, HttpServletResponse response) throws SQLException, ServletException, IOException {
        Mesa mesa = parseMesa(req, false);
        try {
            mesaDAO.create(mesa);
            response.sendRedirect(req.getContextPath()+"/mesas");
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }

    private void doUpdate(HttpServletRequest req, HttpServletResponse response) throws SQLException, ServletException, IOException {
        Mesa mesa = parseMesa(req, true);
        try {
            mesaDAO.update(mesa);
            response.sendRedirect(req.getContextPath()+"/mesas");
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }
    private void doDeleteByID(HttpServletRequest req, HttpServletResponse response) throws SQLException, ServletException, IOException {
        long id = Long.parseLong(req.getParameter("id"));
        mesaDAO.delete(id);
        response.sendRedirect(req.getContextPath()+"/mesas");
    }
    private Mesa parseMesa(HttpServletRequest req, boolean withId) throws ServletException {
        try{
            int numero = Integer.parseInt(req.getParameter("numero"));
            int capacidad = Integer.parseInt(req.getParameter("capacidad"));
            String ubicacion = req.getParameter("ubicacion");
            String estado = req.getParameter("estado");

            if (estado == null || estado.isBlank()) throw new ServletException("Estado requerido");
            if (ubicacion == null || ubicacion.isBlank()) throw new ServletException("Ubicacion de la mesa requerido");
            if (numero<=0) throw new ServletException("Numero de mesa no valido");
            if(capacidad<=0 && capacidad>20) throw new ServletException("Capacidad de la mesa no valida");

            Mesa mesa = new Mesa(null, numero, capacidad, ubicacion.trim(), estado.trim());
            if(withId) mesa.setIdMesa(Long.parseLong(req.getParameter("id_mesa")));
            return mesa;
        }catch (NumberFormatException | ServletException ex){
            throw new ServletException("Datos invalidos",ex);
        }
    }
}
