/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrodetemperaturas_01;

/**
 *
 * @author User
 */
public class RegistrodeTemperaturas_01 {


    public static void main(String[] args) {
        
        String[] ciudades = {"Quito", "Guayaquil"};

        
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

        
        int semanas = 2;

        
        double[][][] temperaturas = new double[ciudades.length][dias.length][semanas];

       
        for (int c = 0; c < ciudades.length; c++) {
            for (int d = 0; d < dias.length; d++) {
                for (int s = 0; s < semanas; s++) {
                    if (ciudades[c].equals("Quito")) {
                        
                        temperaturas[c][d][s] = (s == 0) ? 21.50 : 22.75;
                    } else {
                        
                        temperaturas[c][d][s] = (s == 0) ? 27 : 29;
                    }
                }
            }
        }

        
        for (int c = 0; c < ciudades.length; c++) {
            System.out.println("Promedios de temperaturas para " + ciudades[c] + ":");
            for (int s = 0; s < semanas; s++) {
                double suma = 0;
                for (int d = 0; d < dias.length; d++) {
                    suma += temperaturas[c][d][s];
                }
                double promedio = suma / dias.length;
                System.out.printf("Semana %d: %.2f°C%n", s + 1, promedio);
            }
            System.out.println();
        }
    }
}