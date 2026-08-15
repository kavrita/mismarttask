package com.smarttask.service;

import com.smarttask.model.Tarea;
import com.smarttask.repository.TareasRepository;

import java.util.List;

public class GestorTareas implements Accionable {

    private List<Tarea> tareas;
    private int siguienteId;
    private TareasRepository repository;

    public GestorTareas() {
        this.repository = new TareasRepository();
        this.tareas = repository.cargarTareas();
        this.siguienteId = repository.obtenerSiguienteId(tareas);
    }

    @Override
    public void agregarTarea(Tarea tarea) {
        tarea.setId(siguienteId);
        siguienteId++;
        tareas.add(tarea);
    }

    @Override
    public void listarTareas() {
        System.out.println("TAREAS ACTIVAS");
        for (Tarea tarea : tareas) {
            if (!tarea.isCompletado()) {
                System.out.println(tarea.toString());
            }
        }

        System.out.println("TAREAS COMPLETADAS");
        for (Tarea tarea : tareas) {
            if (tarea.isCompletado()) {
                System.out.println(tarea.toString());
            }
        }
    }

    @Override
    public void eliminarTarea(int id) {
        Tarea encontrada = buscarPorId(id);
        if (encontrada != null) {
            tareas.remove(encontrada);
        } else {
            System.out.println("Tarea no encontrada.");
        }
    }

    @Override
    public void marcarComoCompletada(int id) {
        Tarea encontrada = buscarPorId(id);
        if (encontrada != null) {
            encontrada.setCompletado(true);
        } else {
            System.out.println("Tarea no encontrada.");
        }
    }

    public Tarea buscarPorId(int id) {
        for (Tarea tarea : tareas) {
            if (tarea.getId() == id) {
                return tarea;
            }
        }
        return null;
    }

    public List<Tarea> getTareas() {
        return tareas;
    }

    /**
     * Guarda todas las tareas en el archivo persistente
     */
    public void guardarTareas() {
        repository.guardarTareas(tareas);
    }
}
