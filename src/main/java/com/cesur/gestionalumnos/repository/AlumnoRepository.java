package com.cesur.gestionalumnos.repository;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;

import com.cesur.gestionalumnos.model.Alumno;

public class AlumnoRepository {
    
    private Path ruta;

    public AlumnoRepository(Path ruta) {
        this.ruta = ruta;
    }

    public void guardar(Alumno alumno) throws IOException {
        
        
        if(Files.exists(ruta) == false) {

            Files.createDirectories(ruta.getParent());
            
            try (BufferedWriter writer = Files.newBufferedWriter(ruta, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
                writer.write(alumno.getNombre() + ";" + alumno.getEdad() + ";" + alumno.getCiclo());
                writer.newLine(); 
            }

        } else {
            try (BufferedWriter writer = Files.newBufferedWriter(ruta, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
                writer.write(alumno.getNombre() + ";" + alumno.getEdad() + ";" + alumno.getCiclo());
                writer.newLine(); 
            }
        }
        
    }

    public void guardarTodos(ArrayList<Alumno> alumnos) throws IOException {

        for(Alumno alumno: alumnos) {
            guardar(alumno);
        }
    }

    

    public ArrayList<Alumno> obtenerTodos() throws IOException {

        ArrayList<Alumno> lista = new ArrayList<>();

        if(Files.exists(ruta) == true) {

            try (BufferedReader reader = Files.newBufferedReader(ruta)) {
                
                String linea;

                while((linea = reader.readLine()) != null) {

                    String[] datos = linea.split(";");

                    int edad = Integer.parseInt(datos[1]);

                    Alumno alumno = new Alumno(datos[0], edad, datos[2]);

                    lista.add(alumno);
                }
                
            }
            
            return lista;

        } else {
            return lista;
        }
    }

    public ArrayList<Alumno>buscarPorNombre(String nombre) throws IOException {
        
        ArrayList<Alumno> resultados = new ArrayList<>();

        ArrayList<Alumno> alumnos = obtenerTodos();

        for(Alumno alumno: alumnos) {
            String nombre1 = alumno.getNombre();

            boolean coincide = (nombre1.toLowerCase()).contains(nombre.toLowerCase());

            if(coincide == true) {
                resultados.add(alumno);
            }
        }

        return resultados;
    }

    public boolean eliminarPorNombre(String nombre) throws IOException {
        
        ArrayList<Alumno> alumnos = obtenerTodos();

        boolean encontrado = false;

        for(int i = 0; i < alumnos.size(); i++) {

            String nombre1 = alumnos.get(i).getNombre();
            if (nombre1.equalsIgnoreCase(nombre)) {
                encontrado = true;
                alumnos.remove(i);
                break;
            }
            
        }
        
        if(encontrado == true) {
            sobrescribirTodos(alumnos);
        }
        
        return encontrado;
    }

    public void sobrescribirTodos(ArrayList<Alumno> alumnos) throws IOException {

        Files.createDirectories(ruta.getParent());

        try (BufferedWriter writer = Files.newBufferedWriter(ruta, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {    
            
            for(Alumno alumno: alumnos) {
                writer.write(alumno.getNombre() + ";" + alumno.getEdad() + ";" + alumno.getCiclo());
                writer.newLine(); 
            }
        }
        
    }
    
}