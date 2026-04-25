package java_lista_4;

import java.util.Scanner;

public class at_4 {
    public static void main(String[] args) {
        {
            System.out.println("digite sua idade");
            Scanner sc = new Scanner(System.in);
            int num1 = sc.nextInt();
            String nm = (num1 >= 5 && num1 <= 7) ? "infantil" :
                    (num1 >= 8 && num1 <= 17) ? "juvenil" : "senior";
            System.out.println(nm);
        }
    }
}
