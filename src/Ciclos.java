import java.util.Scanner;

public class Ciclos {

    public static Scanner lea = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;
        int numOne, numTwo;

        do {
            System.out.println("Opcion 1: Registrate");
            System.out.println("Opcion 2: Suma de numeros Pares");
            System.out.println("Opcion 3: Factorial");
            System.out.println("Opcion 4: Salir");
            System.out.print("Ingresa la opcion del menu: ");

            opcion = lea.nextInt();

            switch (opcion) {
                case 1: {
                    Texto();
                    break;
                }

                case 2: {
                    SumaPares();
                    System.out.println("La suma de los numeros es: " + SumaPares());
                    System.out.println(" ");
                    break;

                }

                case 3: {
                    Factorial();
                    System.out.println(" ");
                    break;
                }

                default: {
                    System.out.println("Opcion no valida");
                }
            }

        } while (opcion != 4);
    }

    public static void Texto (){
        String name;
        System.out.println("Ingrese el nombre del texto:");
        name = lea.nextLine();
        System.out.println("Bienvenido " + name);
    }

    public static int SumaPares (){
        int par = 2, suma = 0;
        while(par <= 100){
            System.out.println(par);
            par += 2;
            suma = suma + par;
        }
        return suma;
    }

    public static int Factorial(){
        int factorial = 1, res, num;
        System.out.print("Ingrese un numero: ");
        num = lea.nextInt();

        for(int i = 1; i <= num; i++){
            res = factorial;
            factorial = factorial * i;
            System.out.println(res + " x " + i + " = " + factorial);
        }

        System.out.println("Factorial de " + num + " es : " + factorial);
        return factorial;
    }
}
