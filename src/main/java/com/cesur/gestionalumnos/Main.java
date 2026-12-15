package com.cesur.gestionalumnos;

import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

import com.cesur.gestionalumnos.model.Alumno;
import com.cesur.gestionalumnos.model.Estadisticas;
import com.cesur.gestionalumnos.repository.AlumnoJsonRepository;
import com.cesur.gestionalumnos.repository.AlumnoRepository;
import com.cesur.gestionalumnos.service.AlumnoService;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Path ruta = Path.of("datos", "alumnos.txt");

        AlumnoRepository repository = new AlumnoRepository(ruta);

        AlumnoJsonRepository jsonRepository = new AlumnoJsonRepository();

        AlumnoService service = new AlumnoService(repository, jsonRepository);

        int opt = 0;
        
        do {
            
            System.out.println("===== GESTION DE ALUMNOS =====");
            System.out.println("");
            System.out.println("1. Registrar alumno");
            System.out.println("2. Mostrar alumnos");
            System.out.println("3. Buscar alumno");
            System.out.println("4. Eliminar alumno");
            System.out.println("5. Exportar alumnos a JSON");
            System.out.println("6. Importar alumnos desde JSON");
            System.out.println("7. Buscar alumno por ciclo");
            System.out.println("8. Modificar alumno");
            System.out.println("9. Exportar alumnos por ciclo");
            System.out.println("10. Mostrar estadisticas");
            System.out.println("0. Salir");
            System.out.println("");
            System.out.print("Selecciona una opción: ");
            opt = sc.nextInt();

            sc.nextLine();

            switch(opt) {
                case 1:

                    try {

                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                    
                        System.out.print("Edad: ");
                        int edad = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Ciclo: ");
                        String ciclo = sc.nextLine();
                        
                        service.registrarAlumno(nombre, edad, ciclo);
                        
                        System.out.println("");
                        System.out.println("Alumno registrado correctamente!!");
                        System.out.println("");
                        System.out.println("");

                    } catch(IOException e) {
                        e.printStackTrace();
                    }
                    
                    break;

                case 2:
                    try {
                        ArrayList<Alumno> alumno = service.listarAlumnos();

                        if(alumno.isEmpty()) {
                            System.out.println("No hay ningún alumno");
                        }

                        System.out.println("===== ALUMNOS REGISTRADOS =====");
                        System.out.println("");

                        for(Alumno alumnos: alumno) {
                            
                            System.out.println(alumnos);

                        }

                        System.out.println("");

                    } catch(IOException e) {
                        e.printStackTrace();
                    }
                    
                    break;

                case 3:
                    
                    buscarAlumno(sc, service);
                    System.out.println("");

                    break;

                case 4:
                    eliminarAlumno(sc, service);
                    System.out.println("");
                    break;
                
                case 5:
                    exportarAlumnos(sc, service);
                    System.out.println("");
                    break;

                case 6:
                    importarAlumnos(sc, service);
                    System.out.println("");
                    break;

                case 7:
                    buscarAlumnoPorCiclo(sc, service);
                    System.out.println("");
                    break;

                case 8:
                    modificarAlumno(sc, service);
                    System.out.println("");
                    break;
                
                case 9:
                    exportarAlumnosPorCiclo(sc, service);
                    System.out.println("");
                    break;
                    
                case 10: 
                    mostrarEstadisticas(service);
                    System.out.println("");
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    return;
                
            }

        } while(true);
        

    }

    private static void buscarAlumno(Scanner sc, AlumnoService service) {
        
        System.out.print("Introduce el nombre del alumno: ");
        String nombre = sc.nextLine();
        
        try {
            ArrayList<Alumno> resultado = service.buscarPorNombre(nombre);

            if(resultado.isEmpty()) {
                System.out.println("No hay resultados que coincidan con: " + nombre);
                
            } else {
                for(Alumno alumno: resultado) {
                    System.out.println(alumno);
                }
            }
        } catch(IOException e) {
            e.printStackTrace();
        }
        
    }

    private static void eliminarAlumno(Scanner sc, AlumnoService service) {

        System.out.print("Introduce el nombre del alumno a eliminar: ");
        String nombre = sc.nextLine();
        try {
            boolean resultado = service.eliminarAlumno(nombre);

            if(resultado == true) {
                System.out.println("Se ha eliminado el usuario: " + nombre + " correctamente.");
            } else {
                System.out.println("No hay ningún usuario que coincida con: " + nombre);
            }

        } catch(IOException e) {
            e.printStackTrace();
        }
        
    }

    private static void exportarAlumnos(Scanner sc, AlumnoService service) {
        System.out.print("Introduce la ruta del archivo JSON: ");

        String nombreArchivo = sc.nextLine();

        try {

            Path rutaJson = Path.of(nombreArchivo);

            service.exportarAlumnos(rutaJson);

            System.out.println("Alumnos exportados correctamente.");

        } catch (IOException | InvalidPathException e) {

            System.out.println("Error al exportar: " + e.getMessage());
        }
    }

    private static void importarAlumnos(Scanner sc, AlumnoService service) {
        System.out.println("===== IMPORTAR ALUMNOS =====");
        System.out.println("");
        System.out.println("1. Añadir alumnos a los existentes");
        System.out.println("2. Reemplazar todos los alumnos");
        System.out.println("3. Cancelar");
        System.out.print("Selecciona una opción: ");

        String opcion = sc.nextLine();

        switch(opcion) {

            case "1":

                System.out.print("Introduce la ruta del archivo JSON: ");

                String nombreArchivo = sc.nextLine();

                try {

                    Path rutaJson = Path.of(nombreArchivo);

                    service.importarAlumnos(rutaJson);

                    System.out.println("Alumnos importados correctamente.");

                } catch (IOException | InvalidPathException e) {

                    System.out.println("Error al importar: " + e.getMessage());
                }

                break;

            case "2":

                System.out.print("Introduce la ruta del archivo JSON: ");

                String archivo = sc.nextLine();

                System.out.println("ATENCIÓN: se reemplazarán todos los alumnos existentes.");

                System.out.print("¿Deseas continuar? (S/N): ");

                String confirmacion = sc.nextLine();

                if (confirmacion.equalsIgnoreCase("S")) {

                    try {

                        Path rutaJson = Path.of(archivo);

                        service.importarYReemplazarAlumnos(rutaJson);

                        System.out.println("Alumnos importados correctamente.");

                    } catch (IOException | InvalidPathException e) {

                        System.out.println("Error al importar: " + e.getMessage());
                    }

                } else {

                    System.out.println("Operación cancelada.");
                }

                break;

            case "3":

                System.out.println("Operación cancelada.");
                break;

            default:

                System.out.println("Opción incorrecta.");
                break;

        }

    }

    public static void buscarAlumnoPorCiclo(Scanner sc, AlumnoService service) {
        
        System.out.print("Introduce el ciclo del alumno: ");
        String ciclo = sc.nextLine();
            
        try {
            ArrayList<Alumno> resultado = service.buscarPorCiclo(ciclo);
            if(resultado.isEmpty()) {
                System.out.println("No hay resultados que coincidan con el ciclo: " + ciclo);
                
            } else {
                for(Alumno alumno: resultado) {
                    System.out.println(alumno);
                }
           }
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    private static void modificarAlumno(Scanner sc, AlumnoService service) {
        System.out.print("Introduce el nombre del alumno a modificar: ");
        String nombre = sc.nextLine();
        
        System.out.print("Introduce el nuevo nombre: ");
        String nuevoNombre = sc.nextLine();

        System.out.print("Introduce la nueva edad: ");
        int edad = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer

        System.out.print("Introduce el nuevo ciclo: ");
        String ciclo = sc.nextLine();

        System.err.println("");

        try {
            boolean resultado = service.modificarAlumno(nombre, nuevoNombre, edad, ciclo);

            if(resultado == true) {
                System.out.println("Alumno modificado correctamente.");
            } else {
                System.out.println("No se encontró ningún alumno con el nombre: " + nombre);
            }
        } catch(IOException e) {
            e.printStackTrace();
        }

    }

    private static void exportarAlumnosPorCiclo(Scanner sc, AlumnoService service) {
        System.out.print("Introduce la ruta del archivo JSON: ");
        String nombreArchivo = sc.nextLine();

        System.out.print("Introduce el ciclo de los alumnos a exportar: ");
        String ciclo = sc.nextLine();

        try {
            Path rutaJson = Path.of(nombreArchivo);

            boolean resultado = service.exportarAlumnosPorCiclo(rutaJson, ciclo);

            if(resultado == true) {
                System.out.println("Alumnos exportados correctamente.");
            } else {
                System.out.println("No hay alumnos que coincidan con el ciclo: " + ciclo);
            }

        } catch (IOException | InvalidPathException e) {
            System.out.println("Error al exportar: " + e.getMessage());
        }
    }

    private static void mostrarEstadisticas(AlumnoService service) {

        try {

            Estadisticas estadisticas = service.calcularEstadisticas();

            if (estadisticas == null) {
                System.out.println("No hay alumnos registrados.");
                return;
            }

            System.out.println("===== ESTADISTICAS =====");
            System.out.println("");

            System.out.println("Total de alumnos: " + estadisticas.getTotal());

            System.out.printf("Edad media: %.2f años%n", estadisticas.getMedia());

            System.out.println("");

            System.out.println("Alumno de mayor edad:");
            System.out.println(estadisticas.getMayor());

            System.out.println("");

            System.out.println("Alumno de menor edad:");
            System.out.println(estadisticas.getMenor());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
