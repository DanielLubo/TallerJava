import java.util.Scanner;

public class Factorial {
    public static void main(String[] args){
        Scanner lea = new Scanner(System.in);
        int i, f, resultado, num;

        f= 1;
        i = 0;
        resultado = 0;

        System.out.print("Ingres el numero a saber su factorial : ");
        num = lea.nextInt();

        System.out.println("El factorial del numero " + num + " : ");
        for (int j = 0; j < num; j++) {

            resultado = f;
            i ++;
            f = f * i;
            if( i > 1){
                System.out.println( resultado + " x " + i + " = "+ f );
            }
        }
        System.out.println("El factorial de " + num + " es : " + f);
    }
}