package java_lista_4;

import java.util.Scanner;

public class at_9 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("por favor digite uma letra");
        String num =sc.nextLine();
        if (num.equals("a")||num.equals("A")){
            System.out.println("voce digitou a vogal A");
        } else if (num.equals("e")||num.equals("E")) {
            System.out.println("voce digitou a vogal E");
        } else if (num.equals("i")||num.equals("I")) {
            System.out.println("voce digiteou a vogal I");
        } else if (num.equals("o")||num.equals("O")) {
            System.out.println("voce digitou a vogal O");
        } else if (num.equals("u")||num.equals("U")) {
            System.out.println("voce digitou a vogal U");
        }else {
            System.out.println("nao e uma vogal");
        }
        sc.close();
    }
}
