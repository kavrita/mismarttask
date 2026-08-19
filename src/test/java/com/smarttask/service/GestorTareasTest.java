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

        // Crear tarea normal con ID inicial 0
        Tarea tarea1 = new TareaNormal(0, "Comprar pan");

        // Comprobar valores iniciales
        assertEquals(0, tarea1.getId());
        assertEquals("Comprar pan", tarea1.getNombre());
        assertFalse(tarea1.isCompletado());

        // Probar setter del nombre
        tarea1.setNombre("Comprar pan actualizado");
        assertEquals("Comprar pan actualizado", tarea1.getNombre());

        // Probar setter del estado
        tarea1.setCompletado(true);
        assertTrue(tarea1.isCompletado());

        // Volver a dejarla pendiente
        tarea1.setCompletado(false);
        assertFalse(tarea1.isCompletado());

        // Agregar tarea al gestor
        gestor.agregarTarea(tarea1);

        // El gestor debe asignar ID automáticamente
        assertEquals(1, tarea1.getId());

        // Crear tarea urgente con ID inicial 0
        TareaUrgente tarea2 =
                new TareaUrgente(0, "Pagar factura", 3);

        // Comprobar datos de la tarea urgente
        assertEquals(0, tarea2.getId());
        assertEquals("Pagar factura", tarea2.getNombre());
        assertEquals(3, tarea2.getDiasLimite());
        assertFalse(tarea2.isCompletado());

        // Probar setter de días límite
        tarea2.setDiasLimite(5);
        assertEquals(5, tarea2.getDiasLimite());

        // Con 5 días no está vencida
        assertFalse(tarea2.estaVencida());

        // Con 0 días está vencida
        tarea2.setDiasLimite(0);
        assertTrue(tarea2.estaVencida());

        // Con días negativos también está vencida
        tarea2.setDiasLimite(-1);
        assertTrue(tarea2.estaVencida());

        // Agregar tarea urgente
        gestor.agregarTarea(tarea2);

        // Debe recibir el siguiente ID
        assertEquals(2, tarea2.getId());

        // Deben existir dos tareas
        assertEquals(2, gestor.getTareas().size());

        // Probar setters de ID
        tarea1.setId(10);
        assertEquals(10, tarea1.getId());

        // Restaurar ID para mantener coherencia
        tarea1.setId(1);
        assertEquals(1, tarea1.getId());
    }

    @Test
    public void testListarTareas() {

        // Crear y agregar tarea normal
        TareaNormal tarea1 =
                new TareaNormal(0, "Comprar pan");

        gestor.agregarTarea(tarea1);

        // Crear y agregar tarea urgente
        TareaUrgente tarea2 =
                new TareaUrgente(0, "Pagar factura", 3);

        gestor.agregarTarea(tarea2);

        // Verificar que ambas comienzan activas
        assertFalse(tarea1.isCompletado());
        assertFalse(tarea2.isCompletado());

        // Capturar salida de consola
        ByteArrayOutputStream salida =
                new ByteArrayOutputStream();

        PrintStream salidaOriginal = System.out;

        System.setOut(new PrintStream(salida));

        gestor.listarTareas();

        System.setOut(salidaOriginal);

        String resultado = salida.toString();

        // Verificar encabezados
        assertTrue(resultado.contains("TAREAS ACTIVAS"));
        assertTrue(resultado.contains("TAREAS COMPLETADAS"));

        // Verificar nombres
        assertTrue(resultado.contains("Comprar pan"));
        assertTrue(resultado.contains("Pagar factura"));

        // Verificar tipos
        assertTrue(resultado.contains("[NORMAL]"));
        assertTrue(resultado.contains("[URGENTE]"));

        // Verificar información de la tarea urgente
        assertTrue(resultado.contains("Dias limite: 3"));

        // Verificar que toString() de TareaNormal funciona
        assertTrue(tarea1.toString().contains("[NORMAL]"));
        assertTrue(tarea1.toString().contains("ID: 1"));
        assertTrue(tarea1.toString().contains("Comprar pan"));

        // Verificar que toString() de TareaUrgente funciona
        assertTrue(tarea2.toString().contains("[URGENTE]"));
        assertTrue(tarea2.toString().contains("ID: 2"));
        assertTrue(tarea2.toString().contains("Pagar factura"));
        assertTrue(tarea2.toString().contains("Dias limite: 3"));

        // Marcar tarea urgente como completada
        tarea2.setCompletado(true);

        assertTrue(tarea2.isCompletado());

        // Volver a listar para comprobar grupo de completadas
        salida = new ByteArrayOutputStream();

        System.setOut(new PrintStream(salida));

        gestor.listarTareas();

        System.setOut(salidaOriginal);

        resultado = salida.toString();

        assertTrue(resultado.contains("TAREAS COMPLETADAS"));
        assertTrue(resultado.contains("Pagar factura"));
    }

    @Test
    public void testMarcarComoCompletada() {

        // Crear tarea normal
        Tarea tarea1 =
                new TareaNormal(0, "Comprar pan");

        gestor.agregarTarea(tarea1);

        // Debe comenzar incompleta
        assertFalse(tarea1.isCompletado());

        // Marcar como completada
        gestor.marcarComoCompletada(tarea1.getId());

        // Verificar cambio de estado
        assertTrue(
                gestor.buscarPorId(tarea1.getId()).isCompletado()
        );

        // Crear segunda tarea
        Tarea tarea2 =
                new TareaNormal(0, "Lavar el auto");

        gestor.agregarTarea(tarea2);

        // Debe comenzar incompleta
        assertFalse(
                gestor.buscarPorId(tarea2.getId()).isCompletado()
        );

        // Comprobar búsqueda por ID
        assertEquals(
                tarea2,
                gestor.buscarPorId(tarea2.getId())
        );

        // Buscar un ID inexistente
        assertEquals(
                null,
                gestor.buscarPorId(999)
        );
    }
}