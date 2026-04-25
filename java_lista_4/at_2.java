package java_lista_4;

import java.util.Scanner;

public class at_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira tre números e diremos se forma um triangulo ou não");
        double num;
        double num1;
        double num2;
        num= sc.nextDouble();
        num1= sc.nextDouble();
        num2= sc.nextDouble();
        String letra = (num+num1>num2&&num+num2>num1&&num2+num1>num)?"É um triangulo":"Não é um triangulo";
        System.out.println(letra);
    }
}
