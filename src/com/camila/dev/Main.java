package com.camila.dev;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            TaskManager taskManager = new TaskManager();
            int option = 0;

            do {
                System.out.println("\n--- GESTOR DE TAREAS ---");
                System.out.println("1. Crear tarea");
                System.out.println("2. Listar tareas");
                System.out.println("3. Marcar como completada");
                System.out.println("4. Eliminar Tarea");
                System.out.println("5. Salir");
                System.out.print("Elija una opción: ");


                if (scanner.hasNextInt()) {
                    option = scanner.nextInt();
                    scanner.nextLine();
                } else {
                    System.out.println("Por favor, introduzca un número válido.");
                    scanner.nextLine();
                    continue;
                }

                if (option == 1) {
                    System.out.print("Escriba la descripción de la tarea: ");
                    String description = scanner.nextLine();

                    Priority selectPriority = null;

                    while (selectPriority == null) {
                        System.out.println("Seleccione Prioridad (1.ALTA, 2.MEDIA, 3.BAJA): ");
                        if (scanner.hasNextInt()) {
                            int priorityOption = scanner.nextInt();
                            scanner.nextLine(); //Limpiar Buffer

                            if (priorityOption == 1) selectPriority = Priority.ALTA;
                            else if (priorityOption == 2) selectPriority = Priority.MEDIA;
                            else if (priorityOption == 3) selectPriority = Priority.BAJA;
                            else {
                                System.out.println("Error: '" + priorityOption + "' no es una opción válida. Intente de nuevo.");
                            }

                        } else {
                            System.out.println("Ingrese un número válido.");
                            scanner.nextLine();
                        }
                    }

                    taskManager.addTask(new Task(description, selectPriority));
                    System.out.println("Tarea creada correctamente con prioridad " + selectPriority);


                } else if (option == 2) {
                    ArrayList<Task> tasks = taskManager.getListaDeTareas();
                    if (tasks.isEmpty()) {
                        System.out.println("La lista está vacía.");
                    } else {

                        System.out.println("\n--- LISTA DE TAREAS---");

                        for (Task task : tasks ){
                            System.out.println(task);
                        }
                    }

                } else if (option == 3) {
                    System.out.print("Ingrese el ID de la tarea a completar: ");
                    int taskIdToComplete = scanner.nextInt();

                    if (taskManager.markTaskAsCompleted(taskIdToComplete)) {
                        System.out.println("Tarea completada correctamente.");
                    } else {
                        System.out.println("Error: No se encontró ninguna tarea con ese ID");
                    }

                } else if (option == 4) {
                    System.out.print("Ingrese el ID de la tarea a eliminar: ");
                    int taskIdToDelete = scanner.nextInt();

                    if (taskManager.deleteTask(taskIdToDelete)) {
                        System.out.println("Tarea eliminada correctamente.");
                    } else {
                        System.out.println("Error: No se encontró ninguna tarea con ese ID");
                    }
                }

            } while (option != 5);

            System.out.println("Saliendo del programa... ¡Hasta luego!");
            scanner.close();
        }
    }

