import java.util.Scanner;

public class EjercicoDos {
    public static void main(String[] args){
        Scanner lea =  new Scanner(System.in);
        int num;

        System.out.println("Ingresa un numero pa: ");
        num = lea.nextInt();

        if(num == 0) {
            System.out.println("El numero es nulo");
        } else if (num > 0){
            System.out.println("El numero es positivo");
        }   else {
            System.out.println("El numero es negativo");
        }
    }
}
