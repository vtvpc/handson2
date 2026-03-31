

package com.mycompany.handson;
import java.util.Scanner;

public class Handson {

    public static void main(String[] args) {
        // Cria o Scanner para capturar a entrada do usuário
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite uma string para análise: ");
        String texto = scanner.nextLine();
        
        // Chama o método que fará a contagem
        Handson(texto);
        
        scanner.close();
    }

    public static void Handson(String texto) {
        // Variáveis para armazenar as contagens
        int letras = 0;
        int espacos = 0;
        int numeros = 0;
        int outros = 0;

        // Converte a string em um array de caracteres para facilitar a iteração
        char[] arrayCaracteres = texto.toCharArray();

        // Laço de repetição para analisar cada caractere individualmente
        for (int i = 0; i < arrayCaracteres.length; i++) {
            char c = arrayCaracteres[i];
            
            // Lógica condicional usando os métodos da classe Character
            if (Character.isLetter(c)) {
                letras++;
            } 
            else if (Character.isDigit(c)) {
                numeros++;
            } 
            else if (Character.isSpaceChar(c)) {
                espacos++;
            } 
            else {
                // Se não for letra, número ou espaço, cai na categoria "outros" (símbolos, pontuação)
                outros++;
            }
        }

        // Exibe os resultados organizados no console
        System.out.println("\n=== RESULTADO DA ANÁLISE ===");
        System.out.println("Texto original: " + texto);
        System.out.println("Letras:  " + letras);
        System.out.println("Números: " + numeros);
        System.out.println("Espaços: " + espacos);
        System.out.println("Outros:  " + outros);
        System.out.println("============================");
    }
}