//Escreva um código que receba o tamanho do lado de um quadrado, calcule sua área e exiba na tela

import java.util.Scanner;

public class tarefa2 {
    
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o tamanho do lado de um quadrado:");
        var sideValue = scanner.nextFloat();
        var squareValue = sideValue * sideValue;
        System.out.printf("Um quadrado de lado %s tem área total de %s", sideValue, squareValue+"\n");
        scanner.close();
    }
}
