package com.espe.restaurant.controller;

import com.espe.restaurant.dao.MeseroDAO;
import com.espe.restaurant.model.Mesero;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/meseros")
public class MeseroController extends HttpServlet {
    private final MeseroDAO meseroDAO = new MeseroDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action==null || action.isBlank()) action ="list";
        try {

            switch (action){
                case "new" -> showForm(req,resp,new Mesero(),"create");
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
                default -> resp.sendRedirect(req.getContextPath() + "/meseros");
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        } catch (ServletException | IllegalArgumentException e) {
            Mesero mesero = new Mesero();
            try {
                mesero = parseMesero(req, action.equals("update"));
            } catch (ServletException ignored) {}
            req.setAttribute("mesero", mesero);
            req.setAttribute("formAction", action);
            req.setAttribute("error", e.getMessage());
            try {
                req.getRequestDispatcher("/WEB-INF/mesero-form.jsp").forward(req, resp);
            } catch (ServletException | IOException ex) {
                throw new ServletException(ex);
            }
        }
    }

    private void doList(HttpServletRequest req, HttpServletResponse response) throws SQLException, ServletException, IOException {
        List<Mesero> meseros = meseroDAO.findAll();
        req.setAttribute("meseros", meseros);
        req.getRequestDispatcher("/WEB-INF/mesero-list.jsp").forward(req,response);
    }

    private void showEdit(HttpServletRequest req, HttpServletResponse response) throws SQLException, IOException, ServletException {
        long id = Long.parseLong(req.getParameter("id"));
        Mesero mesero = meseroDAO.findById(id);
        if(mesero == null){
            response.sendRedirect(req.getContextPath()+"/meseros");
            return;
        }
        showForm(req, response, mesero, "update");
    }

    private void showForm(HttpServletRequest req, HttpServletResponse response, Mesero mesero, String action) throws ServletException, IOException {
        req.setAttribute("mesero", mesero);
        req.setAttribute("formAction",action);
        req.getRequestDispatcher("/WEB-INF/mesero-form.jsp").forward(req,response);
    }

    private void doCreate(HttpServletRequest req, HttpServletResponse response) throws SQLException, ServletException, IOException {
        Mesero mesero = parseMesero(req, false);
        try {
            meseroDAO.create(mesero);
            response.sendRedirect(req.getContextPath()+"/meseros");
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }

    private void doUpdate(HttpServletRequest req, HttpServletResponse response) throws SQLException, ServletException, IOException {
        Mesero mesero = parseMesero(req, true);
        try {
            meseroDAO.update(mesero);
            response.sendRedirect(req.getContextPath()+"/meseros");
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }
    private void doDeleteByID(HttpServletRequest req, HttpServletResponse response) throws SQLException, ServletException, IOException {
        long id = Long.parseLong(req.getParameter("id"));
        meseroDAO.delete(id);
        response.sendRedirect(req.getContextPath()+"/meseros");
    }
    private Mesero parseMesero(HttpServletRequest req, boolean withId) throws ServletException {
        try{
            String nombres = req.getParameter("nombres");
            String apellidos = req.getParameter("apellidos");
            String cedula = req.getParameter("cedula");
            String telefono = req.getParameter("telefono");
            String turno = req.getParameter("turno");
            String estado = req.getParameter("estado");
            if (nombres == null || nombres.isBlank()) throw new ServletException("Debe ingresar sus nombres");
            if (apellidos == null || apellidos.isBlank()) throw new ServletException("Debe ingresar sus apellidos");
            if (cedula == null || cedula.isBlank()) throw new ServletException("Debe ingresar su cedula");
            if (telefono == null || telefono.isBlank()) throw new ServletException("Debe ingresar su telefono");
            if (turno == null || turno.isBlank()) throw new ServletException("Debe ingresar su turno");
            if (estado == null || estado.isBlank()) throw new ServletException("Debe ingresar el estado del mesero");
            if(!cedula.matches("\\d{10}")) throw new ServletException("La cedula debe tener 10 digitos");
            if(!validarCedula(cedula)) throw new ServletException("La cedula ingresada no es vallida");
            if (!telefono.matches("^09\\d{8}$")) throw new ServletException("El telefono debe iniciar con 09 y tener 10 digitos");
            Mesero mesero = new Mesero(null, nombres.trim(), apellidos.trim(), cedula.trim(), telefono.trim(), turno.trim(), estado.trim());
            if(withId) mesero.setIdMesero(Long.parseLong(req.getParameter("id_mesero")));
            return mesero;
        }catch (NumberFormatException | ServletException ex){
            throw new ServletException("Datos invalidos",ex);
        }
    }

    private boolean validarCedula(String cedula){
        int suma = 0;
        int[] coeficientes = {2,1,2,1,2,1,2,1,2};
        int provincia = Integer.parseInt(cedula.substring(0,2));
        if (provincia < 1 || provincia > 24) return false;

        for (int i =0; i<9; i++){
            int digito = Character.getNumericValue(cedula.charAt(i));
            int valor = digito*coeficientes[i];
            if(valor>=10) valor -= 9;
            suma += valor;
        }

        int verificador = (10-(suma %10))%10;
        int ultimoDigito = Character.getNumericValue(cedula.charAt(9));

        return verificador == ultimoDigito;
    }
}
