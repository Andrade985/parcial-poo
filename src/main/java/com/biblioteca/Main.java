package com.biblioteca;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // libro1 con constructor
        Libro libro1 = new Libro("Java POO", "Juan Perez", 10, 2);

        // libro2 por consola
        Libro libro2 = new Libro();

        System.out.println("Ingrese titulo:");
        libro2.setTitulo(sc.nextLine());

        System.out.println("Ingrese autor:");
        libro2.setAutor(sc.nextLine());

        System.out.println("Ingrese numero de ejemplares:");
        libro2.setEjemplares(sc.nextInt());

        libro2.setPrestados(0);

        // libroTextoUNIAC
        LibroTextoUNIAC libroUniac = new LibroTextoUNIAC(
                "Programacion II",
                "Maria Lopez",
                5,
                1,
                "POO",
                "Ingenieria"
        );

        // novela
        Novela novela = new Novela(
                "Historia Antigua",
                "Carlos Ruiz",
                4,
                0,
                "Historica"
        );

        // probar prestamos
        System.out.println("\nPrestamo libro1: " + libro1.prestamo());
        System.out.println("Devolucion libro1: " + libro1.devolucion());

        // imprimir datos
        System.out.println("\n--- LIBRO 1 ---");
        System.out.println(libro1.toString());

        System.out.println("\n--- LIBRO 2 ---");
        System.out.println(libro2.toString());

        System.out.println("\n--- LIBRO UNIAC ---");
        System.out.println(libroUniac.toString());

        System.out.println("\n--- NOVELA ---");
        System.out.println(novela.toString());

        sc.close(); // cerrar scanner
    }
}