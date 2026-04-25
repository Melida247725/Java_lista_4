package java_lista_4;

import java.util.Scanner;

public class at_11 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("por favor digite algum numero");
    double num=sc.nextInt();
    String nm=(num%2==0)?"o numero e par":"o numero e impar";
    System.out.println(nm);
    if (num<100){
        System.out.println("o numero e menor que 100");
    } else if (num>100) {
        System.out.println("o numero e maior que 100");
        sc.close();
    }
}
}
