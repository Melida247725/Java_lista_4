package java_lista_4;

import java.util.Scanner;

public class at_12 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("coloque o valor da sua compra");
    double num = sc.nextInt();
    System.out.println("Se for no cartao digite 2,se for avista digite 1,se for parcelado de 2x digite 3");
    int num2 = sc.nextInt();
    if (num2 == 1) {
        System.out.println("sua compra foi avista e teve o desconto de 10% e valor final foi de:R$" + num * 0.9);
    } else if (num2 == 2) {
        System.out.println("sua compra foi no cartao seu desconto foi de 5%:R$" + num * 0.95);

    } else {
        System.out.println("sua parcela de duas vezes deu 2x de:R$" + num / 2);
    }
    System.out.println("obrigado volte sempre");
    sc.close();
}
}
