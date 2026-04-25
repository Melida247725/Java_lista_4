package java_lista_4;

import java.util.Scanner;

public class at_5 {
    public static void main(String[] args) {
        System.out.println("escreva algum numero interiro");
        Scanner sc= new Scanner(System.in);
        int num=sc.nextInt();
        String nm=(num<100)?"menor que 100":
                (num>200)?"maior que 100":"os numeros estao no intervalos";
        System.out.println(nm);
        sc.close();
    }
}
