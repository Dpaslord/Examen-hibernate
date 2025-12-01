package org.example;

import org.example.opinion.Opinion;
import org.example.pelicula.Pelicula;
import org.example.service.DataService;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal de la aplicación que gestiona la interacción con el usuario.
 * Presenta un menú para realizar operaciones sobre películas y opiniones.
 */
public class Main {
    /**
     * Punto de entrada de la aplicación.
     * Inicializa el DataService y gestiona el menú de opciones para el usuario.
     * @param args Argumentos de la línea de comandos (no se utilizan).
     */
    public static void main(String[] args) {
        DataService dataService = new DataService();
        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("\n------Menú Principal------");
            System.out.println("1. Registrar nueva película");
            System.out.println("2. Añadir opinión a una película");
            System.out.println("3. Obtener opiniones de un usuario");
            System.out.println("4. Listar películas con baja puntuación");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                option = scanner.nextInt();
                scanner.nextLine(); 

                switch (option) {
                    case 1 -> {
                        System.out.println("--- Registrar Nueva Película ---");
                        Pelicula nuevaPelicula = new Pelicula();
                        System.out.print("Título de la película: ");
                        nuevaPelicula.setTitulo(scanner.nextLine());
                        Pelicula peliculaRegistrada = dataService.registrarPelicula(nuevaPelicula);
                        if (peliculaRegistrada != null) {
                            System.out.println("Película registrada exitosamente.");
                        } else {
                            System.out.println("Error al registrar la película.");
                        }
                    }
                    case 2 -> {
                        System.out.println("--- Añadir Opinión a una Película ---");
                        System.out.print("ID de la película: ");
                        Long idPelicula = scanner.nextLong();
                        scanner.nextLine(); 

                        Opinion nuevaOpinion = new Opinion();
                        System.out.print("Nombre de usuario: ");
                        nuevaOpinion.setUsuario(scanner.nextLine());
                        System.out.print("Descripción de la opinión: ");
                        nuevaOpinion.setDescripcion(scanner.nextLine());
                        System.out.print("Puntuación (1-5): ");
                        nuevaOpinion.setPuntuacion(scanner.nextInt());
                        scanner.nextLine(); 

                        dataService.anadirOpinionAPelicula(idPelicula, nuevaOpinion);
                        System.out.println("Opinión añadida a la película con ID: " + idPelicula);
                    }
                    case 3 -> {
                        System.out.println("--- Obtener Opiniones de un Usuario ---");
                        System.out.print("Nombre de usuario: ");
                        String usuario = scanner.nextLine();
                        List<Opinion> opiniones = dataService.obtenerOpinionesDeUsuario(usuario);
                        if (opiniones.isEmpty()) {
                            System.out.println("No se encontraron opiniones para el usuario: " + usuario);
                        } else {
                            System.out.println("Opiniones de " + usuario + ":");
                            opiniones.forEach(opinion -> System.out.println("- " + opinion.getDescripcion() + " (Puntuación: " + opinion.getPuntuacion() + ")"));
                        }
                    }
                    case 4 -> {
                        System.out.println("--- Listar Películas con Baja Puntuación ---");
                        System.out.print("Puntuación máxima para considerar baja: ");
                        int puntuacionMaxima = scanner.nextInt();
                        scanner.nextLine(); 

                        List<Pelicula> peliculasBajaPuntuacion = dataService.listadoPeliculasBajaPuntuacion(puntuacionMaxima);
                        if (peliculasBajaPuntuacion.isEmpty()) {
                            System.out.println("No hay películas con una puntuación media inferior a " + puntuacionMaxima);
                        } else {
                            System.out.println("Películas con baja puntuación:");
                            peliculasBajaPuntuacion.forEach(p -> System.out.println("- " + p.getTitulo()));
                        }
                    }
                    case 0 -> System.out.println("Saliendo del programa.");
                    default -> System.out.println("Opción no válida. Por favor, intente de nuevo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número.");
                scanner.nextLine(); 
                option = -1; 
            } catch (Exception e) {
                System.out.println("Ocurrió un error: " + e.getMessage());
                e.printStackTrace();
                option = -1;
            }
        } while (option != 0);

        scanner.close();
        dataService.close();
    }
}
