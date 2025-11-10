//Escreva um código que receba o nome e a idade de 2 pessoas e imprima a diferença de idade entre elas

import java.util.Scanner;

public class tarefa4 {
    
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o nome da primeira pessoa:");
        var name1 = scanner.next();
        System.out.println("Digite a idade da primeira pessoa:");
        var age1 = scanner.nextInt();
        System.out.println("Digite o nome da Segunda pessoa:");
        var name2 = scanner.next();
        System.out.println("Digite a idade da Segunda pessoa:");
        var age2 = scanner.nextInt();
        if (age1 > age2) {
            var differenceN1N2 = age1 - age2;
            System.out.printf("A diferença de idade de %s e %s é de %s anos", name1, name2, differenceN1N2);
        }else{
            var differenceN1N2 = age2 - age1;
            System.out.printf("A diferença de idade de %s e %s é de %s anos", name2, name1, differenceN1N2);
        }
        

        
        scanner.close();
    
    }
}
    
