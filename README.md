# SmartTask

## Descripción
SmartTask es una aplicación de consola desarrollada en Java para administrar tareas
personales. Permite agregar tareas normales o urgentes, listarlas separadas por estado
(activas y completadas), marcarlas como completadas y eliminarlas. El proyecto fue
desarrollado como Proyecto Final del Módulo 4 — Fundamentos de Programación en Java,
aplicando herencia, interfaces, colecciones y pruebas unitarias con JUnit 5.

## Cómo compilar
El proyecto utiliza Maven. Desde la raíz del repositorio, ejecutar:

```bash
mvn clean compile
```

Para compilar y además ejecutar las pruebas unitarias:

```bash
mvn clean test
```

Para generar el archivo `.jar` ejecutable:

```bash
mvn clean package
```

## Cómo ejecutar
Una vez compilado el proyecto, se puede ejecutar con Maven:

```bash
mvn exec:java -Dexec.mainClass="com.smarttask.Main"
```

O bien, tras generar el `.jar` con `mvn clean package`:

```bash
java -jar target/smarttask.jar
```

También puede ejecutarse directamente desde las clases compiladas:

```bash
java -cp target/classes com.smarttask.Main
```

Al iniciar, la aplicación muestra un menú interactivo con las opciones:

```
1. Agregar tarea
2. Listar tareas
3. Marcar tarea como completada
4. Eliminar tarea
5. Salir
```

## Estructura de clases
```
com.smarttask
├── Main.java                    # Punto de entrada y menú de la aplicación
├── model
│   ├── Tarea.java                # Clase base: id, nombre, completado
│   ├── TareaNormal.java          # Hereda de Tarea, tipo [NORMAL]
│   └── TareaUrgente.java         # Hereda de Tarea, agrega diasLimite y estaVencida()
└── service
    ├── Accionable.java           # Interfaz con las operaciones del gestor
    └── GestorTareas.java         # Implementa Accionable, administra la lista de tareas
                                   # y asigna IDs de forma autoincremental
```

Las pruebas unitarias se encuentran en:

```
com.smarttask.service.GestorTareasTest
├── testAgregarTarea()            # Verifica la asignación automática de ID
├── testListarTareas()            # Verifica la salida del listado de tareas
└── testMarcarComoCompletada()    # Verifica el cambio de estado de una tarea
```

## Enlace al repositorio
https://github.com/<kavrita>/<mismarttask>

