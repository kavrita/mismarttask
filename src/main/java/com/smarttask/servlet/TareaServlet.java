package com.smarttask.servlet;

import com.google.gson.Gson;
import com.smarttask.model.Tarea;
import com.smarttask.model.TareaNormal;
import com.smarttask.model.TareaUrgente;
import com.smarttask.service.GestorTareas;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "TareaServlet", urlPatterns = {"/tareas", "/api/tareas"})
public class TareaServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private transient GestorTareas gestor;
    private transient Gson gson;

    @Override
    public void init() throws ServletException {
        gestor = new GestorTareas();
        gson = new Gson();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        List<Tarea> tareas = gestor.getTareas();
        writeJson(response, tareas);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String nombre = request.getParameter("nombre");
        String tipoParam = request.getParameter("tipo");

        if (nombre == null || nombre.isBlank()) {
            sendError(response, HttpServletResponse.SC_BAD_REQUEST, "El nombre de la tarea es obligatorio.");
            return;
        }

        int tipo = (tipoParam == null || tipoParam.isBlank()) ? 1 : Integer.parseInt(tipoParam);
        Tarea tarea;

        if (tipo == 2) {
            String diasParam = request.getParameter("diasLimite");
            int diasLimite = (diasParam == null || diasParam.isBlank()) ? 1 : Integer.parseInt(diasParam);
            tarea = new TareaUrgente(0, nombre, diasLimite);
        } else {
            tarea = new TareaNormal(0, nombre);
        }

        gestor.agregarTarea(tarea);
        gestor.guardarTareas();

        response.setStatus(HttpServletResponse.SC_CREATED);
        writeJson(response, tarea);
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idParam = request.getParameter("id");

        if (idParam == null || idParam.isBlank()) {
            sendError(response, HttpServletResponse.SC_BAD_REQUEST, "El id de la tarea es obligatorio.");
            return;
        }

        int id = Integer.parseInt(idParam);
        Tarea tarea = gestor.buscarPorId(id);

        if (tarea == null) {
            sendError(response, HttpServletResponse.SC_NOT_FOUND, "Tarea no encontrada.");
            return;
        }

        tarea.setCompletado(true);
        gestor.guardarTareas();
        writeJson(response, tarea);
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idParam = request.getParameter("id");

        if (idParam == null || idParam.isBlank()) {
            sendError(response, HttpServletResponse.SC_BAD_REQUEST, "El id de la tarea es obligatorio.");
            return;
        }

        int id = Integer.parseInt(idParam);
        Tarea tarea = gestor.buscarPorId(id);

        if (tarea == null) {
            sendError(response, HttpServletResponse.SC_NOT_FOUND, "Tarea no encontrada.");
            return;
        }

        gestor.eliminarTarea(id);
        gestor.guardarTareas();

        response.setStatus(HttpServletResponse.SC_OK);
        writeJson(response, "{\"mensaje\":\"Tarea eliminada\"}");
    }

    private void writeJson(HttpServletResponse response, Object obj) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        if (obj instanceof String) {
            response.getWriter().write((String) obj);
            return;
        }

        response.getWriter().write(gson.toJson(obj));
    }

    private void sendError(HttpServletResponse response, int status, String mensaje) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write("{\"error\":\"" + mensaje + "\"}");
    }
}
