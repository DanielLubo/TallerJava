import java.util.Scanner;

public class Casos {
    public static void main(String[] args){
        Scanner lea = new Scanner(System.in);
        int num = 0;

        System.out.print("Ingresa un numero: ");
        num = lea.nextInt();

        switch (num){
            case 1:
                System.out.println("Enero");
                break;
            case 2:
                System.out.println("Febrero");
                break;
            case 3:
                System.out.println("Marzo");
                break;
            case 4:
                System.out.println("Abril");
                break;
            default:
                System.out.println("Opcion no valida pa");
                break;
        }
    }
}
