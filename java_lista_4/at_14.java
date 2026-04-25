package java_lista_4;

import java.util.Scanner;

public class at_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("por favor digite seu salario");
        double num= sc.nextDouble();
        if (num<=2000){
            System.out.println("insento de imposto");
        } else if (num>2000&&num<=5000) {
            System.out.println("imposto de 10%");

        }else {
            System.out.println("imposto de 20%");
        }
        sc.close();
    }
}
