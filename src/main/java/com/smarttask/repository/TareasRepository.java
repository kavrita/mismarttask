package com.smarttask.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.smarttask.model.Tarea;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class TareasRepository {

    private static final String ARCHIVO_DATOS = "tareas.json";
    private final Gson gson;

    public TareasRepository() {
        this.gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(Tarea.class, new TareaDeserializer())
                .create();
    }

    /**
     * Carga todas las tareas desde el archivo JSON
     */
    public List<Tarea> cargarTareas() {
        File archivo = new File(ARCHIVO_DATOS);
        
        // Si el archivo no existe, retornar lista vacía
        if (!archivo.exists()) {
            return new ArrayList<>();
        }

        try (FileReader reader = new FileReader(archivo)) {
            Type tipo = new TypeToken<List<Tarea>>(){}.getType();
            List<Tarea> tareas = gson.fromJson(reader, tipo);
            return tareas != null ? tareas : new ArrayList<>();
        } catch (IOException e) {
            System.out.println("Error al cargar tareas: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Guarda todas las tareas en el archivo JSON
     */
    public void guardarTareas(List<Tarea> tareas) {
        try (FileWriter writer = new FileWriter(ARCHIVO_DATOS)) {
            gson.toJson(tareas, writer);
        } catch (IOException e) {
            System.out.println("Error al guardar tareas: " + e.getMessage());
        }
    }

    /**
     * Obtiene el siguiente ID basado en las tareas existentes
     */
    public int obtenerSiguienteId(List<Tarea> tareas) {
        return tareas.stream()
                .mapToInt(Tarea::getId)
                .max()
                .orElse(0) + 1;
    }
}
