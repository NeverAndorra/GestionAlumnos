package com.cesur.gestionalumnos.repository;

import com.cesur.gestionalumnos.model.Alumno;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

public class AlumnoJsonRepository {

    private ObjectMapper mapper;  //Objeto de jackson que se usa para realizar las conversiones entre Java y JSON

    public AlumnoJsonRepository() {
        this.mapper = new ObjectMapper();
    }

    public ArrayList<Alumno> leer(Path ruta) throws IOException {

        ArrayList<Alumno> alumnos = mapper.readValue(ruta.toFile(), new TypeReference<ArrayList<Alumno>>() {});

        return alumnos;
    }

    public void escribir(Path ruta, ArrayList<Alumno> alumnos) throws IOException {

        mapper.writerWithDefaultPrettyPrinter().writeValue(ruta.toFile(), alumnos);
    }




}