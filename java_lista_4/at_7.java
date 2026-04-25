package java_lista_4;

import java.util.Scanner;

public class at_7 {
    public static void main(String[] args) {
    System.out.println("digite se um numero e vou diser se ele e ou não mutiplo por 7 ou 11 ");
    Scanner sc= new Scanner(System.in);
    int num=sc.nextInt();
    String nm=(num%7==0)?"e um mutiplo de 7":(num%11==0)?"e um mutiplo de 11":
                                             "nao e mutiplo por nem 7 nem por 11";
    System.out.println(nm);
    sc.close();
}
}
