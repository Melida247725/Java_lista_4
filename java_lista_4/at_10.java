package java_lista_4;

import java.util.Scanner;

public class at_10 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("digite a hora que o jogo começou");
        int hora1= sc.nextInt();
        System.out.println("agora a hora que o jogo terminou");
        int hora2= sc.nextInt();
        int duracao =(hora1-hora2);
        int duracao2=((hora1-hora2)+24);
        if (hora1<=hora2){
            System.out.println("o jogo acabou no mesmo dia e durou:"+duracao+"horas");
        }else{
            System.out.println("o jogo acabou no outro diae durou:"+duracao2+"horas");
        }
        sc.close();
    }
}
