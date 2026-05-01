import java.util.Scanner;

public class EjercicioCinco {
    public static void main(String[] args){
        Scanner lea = new Scanner(System.in);
        int num;

        System.out.println("Ingresa un numero pa: ");
        num = lea.nextInt();

        if(num > 0){
            if((num > 60) && (num < 90)){
                System.out.println("El numero si esta dentro del intervalo");
            } else {
                System.out.println("Error pa");
            }
        } else {
            System.out.println("Bro el numero es negativo");
        }
    }
}
