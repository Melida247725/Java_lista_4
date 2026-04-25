package java_lista_4;

import java.util.Scanner;

public class at_8 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("me fale sua altura por favor");
        double altura= sc.nextDouble();
        System.out.println("agora o seu peso");
        double peso=sc.nextDouble();
        double soma=(peso/(altura*altura));
        if (soma<18.5) {
            System.out.println("infelizmente voce esta abaixo do peso");
        } else if (soma>18.5&&soma<25) {
            System.out.println("parabéns peso ideal");

        }else{
            System.out.println("infelizmente voce esta assima do peso");
        }
        sc.close();

    }
}
