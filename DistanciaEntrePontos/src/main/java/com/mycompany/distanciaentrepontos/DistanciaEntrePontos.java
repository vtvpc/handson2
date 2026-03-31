

package com.mycompany.distanciaentrepontos;
import java.util.Scanner;

public class DistanciaEntrePontos {

    public static void main(String[] args) {
        // Cria o Scanner para capturar a entrada do usuário
        Scanner scanner = new Scanner(System.in);
        
        // Raio da Terra constante em quilômetros
        final double RAIO_TERRA = 6371.01;

        // Captura dos dados de entrada
        System.out.print("Latitude da coordenada 1: ");
        double x1 = scanner.nextDouble();
        
        System.out.print("Longitude da coordenada 1: ");
        double y1 = scanner.nextDouble();
        
        System.out.print("Latitude da coordenada 2: ");
        double x2 = scanner.nextDouble();
        
        System.out.print("Longitude da coordenada 2: ");
        double y2 = scanner.nextDouble();

        // Conversão dos valores de graus para radianos
        double x1Rad = Math.toRadians(x1);
        double y1Rad = Math.toRadians(y1);
        double x2Rad = Math.toRadians(x2);
        double y2Rad = Math.toRadians(y2);

        // Aplicação da fórmula (Lei dos Cossenos Esférica)
        double parteSeno = Math.sin(x1Rad) * Math.sin(x2Rad);
        double parteCosseno = Math.cos(x1Rad) * Math.cos(x2Rad) * Math.cos(y1Rad - y2Rad);
        
        double distancia = RAIO_TERRA * Math.acos(parteSeno + parteCosseno);

        // Exibição do resultado esperado
        System.out.println("A distância entre esses pontos é: " + distancia + " km");

        
    }
}
