//Escreva um código que receba a base e a alturade um retângulo, calcule sua área e exiba na tela

import java.util.Scanner;

public class tarefa3 {
    

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a largura do retangulo:");
        var baseValue = scanner.nextFloat();
        System.out.println("Digite a altura do retangulo:");
        var heightValue = scanner.nextFloat();
        if (heightValue <= baseValue) {
            System.out.println("VALOR PARA ALTURA INVALIDO");
        }else{
            var areaRetangle = baseValue * heightValue;
        System.out.printf("O retangulo de base %s e altura %s tem área de %s",baseValue, heightValue, areaRetangle + "\n");
        }



        scanner.close();
    }

}
