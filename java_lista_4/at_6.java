package java_lista_4;

import java.util.Scanner;

public class at_6 {
    public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    System.out.println("por favor digite dois numeros");
    double num1= sc.nextDouble();
    double num2= sc.nextDouble();
    System.out.println("adição:" +(num1+num2));
    System.out.println("subritaçao:" +(num1-num2));
    System.out.println("multiplicaçao:" +(num1*num2));
    System.out.println("divisao:" +(num1/num2));
    sc.close();
}

}
