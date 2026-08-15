package com.smarttask.repository;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.smarttask.model.Tarea;
import com.smarttask.model.TareaNormal;
import com.smarttask.model.TareaUrgente;

import java.lang.reflect.Type;

public class TareaDeserializer implements JsonDeserializer<Tarea> {

    @Override
    public Tarea deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
            throws JsonParseException {
        
        JsonObject jsonObject = json.getAsJsonObject();
        int id = jsonObject.get("id").getAsInt();
        String nombre = jsonObject.get("nombre").getAsString();
        boolean completado = jsonObject.get("completado").getAsBoolean();

        // Si tiene diasLimite, es una TareaUrgente, sino es TareaNormal
        if (jsonObject.has("diasLimite")) {
            int diasLimite = jsonObject.get("diasLimite").getAsInt();
            TareaUrgente tarea = new TareaUrgente(id, nombre, diasLimite);
            tarea.setCompletado(completado);
            return tarea;
        } else {
            TareaNormal tarea = new TareaNormal(id, nombre);
            tarea.setCompletado(completado);
            return tarea;
        }
    }
}
