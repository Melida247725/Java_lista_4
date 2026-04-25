package java_lista_4;

import java.util.Scanner;

public class at_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Coloque um número de 4 digitos e veja se a soma dos dois primeiros com os dois últimos elevada ao quadrado resulta no próprio número");
        int valor= sc.nextInt();
        System.out.println(((valor/100)-(valor/100%1)+(valor%100))*((valor/100)-(valor/100%1)+(valor%100)));
        sc.close();

    }
}
