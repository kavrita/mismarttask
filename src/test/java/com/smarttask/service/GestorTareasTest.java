package com.smarttask.service;

import com.smarttask.model.Tarea;
import com.smarttask.model.TareaNormal;
import com.smarttask.model.TareaUrgente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GestorTareasTest {

    private GestorTareas gestor;

    @BeforeEach
    public void setUp() {
        gestor = new GestorTareas();
    }

    @Test
    public void testAgregarTarea() {
        Tarea tarea1 = new TareaNormal(0, "Comprar pan");
        gestor.agregarTarea(tarea1);
        assertEquals(1, tarea1.getId());

        Tarea tarea2 = new TareaUrgente(0, "Pagar factura", 3);
        gestor.agregarTarea(tarea2);
        assertEquals(2, tarea2.getId());

        assertEquals(2, gestor.getTareas().size());
    }

    @Test
    public void testListarTareas() {
        Tarea tarea1 = new TareaNormal(0, "Comprar pan");
        gestor.agregarTarea(tarea1);

        Tarea tarea2 = new TareaUrgente(0, "Pagar factura", 3);
        gestor.agregarTarea(tarea2);

        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        PrintStream salidaOriginal = System.out;
        System.setOut(new PrintStream(salida));

        gestor.listarTareas();

        System.setOut(salidaOriginal);

        String resultado = salida.toString();
        assertTrue(resultado.contains("TAREAS ACTIVAS"));
        assertTrue(resultado.contains("TAREAS COMPLETADAS"));
        assertTrue(resultado.contains("Comprar pan"));
        assertTrue(resultado.contains("Pagar factura"));
    }

    @Test
    public void testMarcarComoCompletada() {
        Tarea tarea1 = new TareaNormal(0, "Comprar pan");
        gestor.agregarTarea(tarea1);

        gestor.marcarComoCompletada(tarea1.getId());

        assertTrue(gestor.buscarPorId(tarea1.getId()).isCompletado());

        Tarea tarea2 = new TareaNormal(0, "Lavar el auto");
        gestor.agregarTarea(tarea2);
        assertFalse(gestor.buscarPorId(tarea2.getId()).isCompletado());
    }
}
