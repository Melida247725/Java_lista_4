package java_lista_4;

import java.util.Scanner;

public class at_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("por favor escreva o dia de que vc nasceu");
        int dia=sc.nextInt();
        System.out.println("agora o seu mês de nascimento");
        int mes= sc.nextInt();
        String nm=(dia<=19 &&mes==4)?"voce e do signo de Áries":(dia>=21&&mes==3)?"voce e do signo de Áries":"voce nao e do signo de Áries";
        System.out.println(nm);
        sc.close();

    }
}
