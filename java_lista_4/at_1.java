package java_lista_4;

import java.util.Scanner;

public class at_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double num;
        double num1;
        double num2;
        System.out.println("Insira tres números e diremos qual é o maior");
       num= sc.nextDouble();
       num1= sc.nextDouble();
      num2=  sc.nextDouble();

        if (num>num1&&num>num2){
            System.out.println(num+" É o maior");
        } else if (num1>num&&num1>num2) {
            System.out.println(num1+" É o maior");
        } else {
            System.out.println(num2+" É o maior");
        }
    }
}
