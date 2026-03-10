package com.biblioteca;

public class Novela extends Libro {

    private String tipo;

    public Novela(String titulo, String autor, int ejemplares, int prestados, String tipo) {
        super(titulo, autor, ejemplares, prestados);
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String toString() {
        return super.toString() + "\nTipo de novela: " + tipo;
    }
}