

package com.mycompany.questaomultiplaescolha;
import java.util.Scanner;

public class QuestaoMultiplaEscolha {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int tentativas = 0;
        int maxTentativas = 3;
        boolean acertou = false;
        char resposta;

        System.out.println("=== Avaliação: Lógica de Programação e Algoritmos ===");

        // O loop do-while garante que a questão seja exibida pelo menos uma vez
        do {
            System.out.println("\nQuestão: Em um fluxograma de algoritmos, qual forma geométrica é padrão para representar uma tomada de decisão (estrutura condicional, como um if/else)?");
            System.out.println("(a) Retângulo");
            System.out.println("(b) Paralelogramo");
            System.out.println("(c) Losango");
            System.out.println("(d) Elipse");
            System.out.println("(e) Cilindro");
            System.out.print("Escolha uma opção (a, b, c, d, e): ");

            // Captura a entrada, converte para minúscula e pega a primeira letra
            resposta = scanner.next().toLowerCase().charAt(0);
            tentativas++;

            // O switch avalia a resposta fornecida pelo usuário
            switch (resposta) {
                case 'c':
                    System.out.println("\nResposta correta!");
                    System.out.println("Isso ocorreu na tentativa " + tentativas + ".");
                    acertou = true; // Muda a flag para sair do loop
                    break;
                case 'a':
                case 'b':
                case 'd':
                case 'e':
                    System.out.println("\nResposta incorreta.");
                    break;
                default:
                    System.out.println("\nOpção inválida. Contabilizada como resposta incorreta.");
                    break;
            }

        // Continua rodando enquanto o usuário não acertar e não atingir o limite de tentativas
        } while (!acertou && tentativas < maxTentativas);

        // Se o loop terminar e a flag 'acertou' ainda for falsa, o usuário esgotou as chances
        if (!acertou) {
            System.out.println("\nResposta incorreta nas 3 tentativas.");
        }

        scanner.close();
    }
}