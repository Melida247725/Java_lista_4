package java_lista_4;

import java.util.Scanner;

public class at_16 {
    public static void main(String[] args) {
        {
            Scanner sc = new Scanner(System.in);
            System.out.println("por favor digite 3 numeros inteiros");
            double num1 = sc.nextDouble();
            if (num1 % 2 == 0 && num1 % 3 == 0 && num1 % 5 == 0) {
                System.out.println("Seu número é divisivel por 2, 3 e 5");
            } else {
                System.out.println("Seu número não é divisivel por 2, 3 e 5");
            }
            sc.close();
        }
    }
}

