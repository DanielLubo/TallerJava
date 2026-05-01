import java.util.Scanner;

public class EjercicioCuatro {
    public static void main(String[] args){
        Scanner lea = new Scanner(System.in);
        int num;

        System.out.println("Ingresa un numero papu :V : ");
        num = lea.nextInt();


        if(num > 100){
            System.out.println("El numero es mayor a cien");
        } else if( num < 0) {
            System.out.println("EL numero es negativo");
        } else {
            System.out.println("Pues no se pa");
        }
    }
}
