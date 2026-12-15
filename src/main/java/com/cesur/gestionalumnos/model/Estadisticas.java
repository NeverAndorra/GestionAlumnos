package com.cesur.gestionalumnos.model;

public class Estadisticas {

    private int total;
    private double media;
    private Alumno mayor;
    private Alumno menor;

    public Estadisticas(int total, double media, Alumno mayor, Alumno menor) {
        this.total = total;
        this.media = media;
        this.mayor = mayor;
        this.menor = menor;
    }

    public int getTotal() {
        return total;
    }

    public double getMedia() {
        return media;
    }

    public Alumno getMayor() {
        return mayor;
    }

    public Alumno getMenor() {
        return menor;
    }
}