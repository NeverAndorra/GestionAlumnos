package com.cesur.gestionalumnos.service;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

import com.cesur.gestionalumnos.model.Alumno;
import com.cesur.gestionalumnos.repository.AlumnoJsonRepository;
import com.cesur.gestionalumnos.repository.AlumnoRepository;

public class AlumnoService {

    private AlumnoRepository repository;
    private AlumnoJsonRepository jsonRepository;

    public AlumnoService(AlumnoRepository repository, AlumnoJsonRepository jsonRepository) {
        this.repository = repository;
        this.jsonRepository = jsonRepository;
    }

    public void registrarAlumno(String nombre, int edad, String ciclo) throws IOException {

        Alumno alumno = new Alumno(nombre, edad, ciclo);

        repository.guardar(alumno);
        
    }

    public ArrayList<Alumno> listarAlumnos() throws IOException {

        ArrayList<Alumno> lista = repository.obtenerTodos();

        return lista;
    }

    public ArrayList<Alumno>buscarPorNombre(String nombre) throws IOException {
        
        ArrayList<Alumno> resultado = repository.buscarPorNombre(nombre);
        return resultado;
    }

    public boolean eliminarAlumno(String nombre) throws IOException {

        return repository.eliminarPorNombre(nombre);
    }

    public void exportarAlumnos(Path ruta) throws IOException {

        ArrayList<Alumno> alumnos = repository.obtenerTodos();

        jsonRepository.escribir(ruta, alumnos);
    }

    public void importarAlumnos(Path ruta) throws IOException {

        ArrayList<Alumno> alumnos = jsonRepository.leer(ruta);

        repository.guardarTodos(alumnos);
    }

    public void importarYReemplazarAlumnos(Path ruta) throws IOException {

        ArrayList<Alumno> alumnos = jsonRepository.leer(ruta);

        repository.sobrescribirTodos(alumnos);
    }

    public ArrayList<Alumno> buscarPorCiclo(String ciclo) throws IOException {

        ArrayList<Alumno> alumnos = repository.obtenerTodos();

        ArrayList<Alumno> resultado = new ArrayList<>();

        for(Alumno alumno: alumnos) {
            if(alumno.getCiclo().equalsIgnoreCase(ciclo)) {
                resultado.add(alumno);
            }
        }

        return resultado;
    }
}