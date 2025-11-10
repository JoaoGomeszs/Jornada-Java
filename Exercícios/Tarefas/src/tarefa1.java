//Escreva um código que receba o nome e o ano de nascimento de alguém e imprima na tela a seguinte mensagem: "Olá 'Fulano' você tem 'X' anos"
import java.util.Scanner;

public class tarefa1 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Qual é seu nome:");
        var name = scanner.next();
        System.out.println("Quantos anos você tem? :");
        var age = scanner.next();
        System.out.printf("%s você tem %s Anos.", name ,age);
        scanner.close();
    }
}
