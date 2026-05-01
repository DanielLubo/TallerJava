import java.util.Scanner;

public class EjercicioUno {
    public static void main(String[] args) {
        int num1, num2;
        double resultado;
        Scanner lea = new Scanner(System.in);

        System.out.println("Ingresa un numero: ");
        num1 = lea.nextInt();

        System.out.println("Ingresa un segundo numero: ");
        num2 = lea.nextInt();

        if( (num1 % 2) == 0 ){
            resultado = Math.pow(num1, 3);
            System.out.println("El cubo del " + num1 + " es: " + resultado);
        } else {
            resultado = Math.sqrt(num1);
            System.out.println("La raiz del numero es " + num1 + " es: " + resultado);
        };

        if( (num2 % 2) == 0 ){
            resultado = Math.pow(num2, 3);
            System.out.println("El cubo del " + num2 + " es: " + resultado);
        } else {
            resultado = Math.sqrt(num2);
            System.out.println("La raiz del numero es " + num2 + " es: " + resultado);
        };
    }
}
