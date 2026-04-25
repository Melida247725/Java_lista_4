package java_lista_4;

import java.util.Scanner;

public class at_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira três números é diremos se ele triangulo equilatero,isósceles,escaleno ou se ele não é um triangulo");
        double L;
        double J;
        double _7;

        _7 = sc.nextDouble();
        L = sc.nextDouble();
        J = sc.nextDouble();
        if (J+L<=_7||_7+J<=L||L+_7<=J) {
            System.out.println("Não é um triangulo");
        }else if (J==_7&&J==L&&L==_7){
            System.out.println("Triangulo equilatero");
        } else if (J==_7||J==L||_7==L) {
            System.out.println("Triangulo isósceles");
        } else if (L!=J&&L!=_7&&_7!=J) {
            System.out.println("Triangulo escaleno");
        } else {
        }
        sc.close();
    }
}
