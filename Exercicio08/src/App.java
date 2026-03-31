// Guilherme Pablo Sebastião Ferreira
// RA: 1261939500
import java.util.Scanner;
public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numeroSecreto = 42;
        int tentativa = 1;
        boolean acertou = false;

        System.out.println("Tente adivinhar o numero secreto (1 a 100).\n");

        while (tentativa <= 5) {
            System.out.print("Tentativa " + tentativa + ": ");
            int chute = sc.nextInt();

            if (chute == numeroSecreto) {
                System.out.println("\nParabens! Voce acertou na tentativa " + tentativa + "!");
                acertou = true;
                break;
            } else if (chute < numeroSecreto) {
                System.out.println("Muito baixo. Tente um numero maior.\n");
            } else {
                System.out.println("Muito alto. Tente um numero menor.\n");
            }

            tentativa++;
        }

        if (!acertou) {
            System.out.println("Voce nao acertou. O numero secreto era " + numeroSecreto + ".");
        }

        sc.close();
    }
}