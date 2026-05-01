import java.util.Scanner;

public class Funciones {

    public static Scanner lea = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        int numOne, numTwo;

        do {
            System.out.println(" 1 : Registrate");
            System.out.println(" 2 : Imprimir Numeros");
            System.out.println(" 3 : Hayar Numero Mayor");
            System.out.println(" 4 : Imprimir Descendentes");
            System.out.println(" 5 : Imprimir Descendentes");
            System.out.println(" 6 : Sumar Numeros");
            System.out.println(" 7 : Restar Numeros");
            System.out.println(" 8 : Salir");
            System.out.print("Ingresa la opcion del menu: ");
            opcion = lea.nextInt();

            switch (opcion) {
                case 1: {
                    registro();
                    System.out.println(" ");
                    break;
                }

                case 2: {
                    System.out.println("Has seleccionado imprimir numeros ");
                    imprimirNumeros();
                    System.out.println(" ");
                    break;
                }

                case 3 : {
                    System.out.println("Has seleccionado hayar el mayor numero");
                    System.out.println("El mayor numero es: " + hayarMayor());
                    break;
                }

                case 4 : {
                    System.out.println("Has seleccionado imprimir descendentes ");
                    imprimirDescendentes();
                    System.out.println(" ");
                    break;
                }

                case 5 : {
                    System.out.println("Has Selecccionado Opcion 5 ");
                    break;
                }

                case 6 : {
                    System.out.println("Has seleccionado SUMAR numeros");
                    System.out.println("Ingresa el primer numero: ");
                    numOne = lea.nextInt();

                    System.out.println("Ingresa el segundo numero: ");
                    numTwo = lea.nextInt();

                    int resultadoSuma = sumar(numOne, numTwo);
                    System.out.println("El resultado de la suma: "+ resultadoSuma);
                    break;

                }

                case 7 : {
                    System.out.println("Has seleccionado RESTAR numeros");
                    System.out.println("Ingresa el primer numero: ");
                    numOne = lea.nextInt();

                    System.out.println("Ingresa el segundo numero: ");
                    numTwo = lea.nextInt();

                    int resultadoResta = restar(numOne, numTwo);
                    System.out.println("El resultado de la resta: " + resultadoResta);

                    break;
                }

                default: {
                    System.out.println("Opcion no valida");
                }
            }

        } while (opcion != 8);
    }

    public static String registro(){
        String name;
        System.out.print("Ingresa tu nombre: ");
        name = lea.nextLine();
        System.out.println("Bienvenido " + name);
        return name;
    }

    public static int imprimirNumeros(){
        int contador = 0;
        for(int i = 1; i <= 50; i++){
            contador += 2;
            System.out.println(contador);
        }
        return contador;
    }

    public static int imprimirDescendentes(){
        for(int i = 100; i > 0; i--){
            System.out.println(i);
        }

        return 100;
    }


    public static int hayarMayor(){

        int cantNum, num;
        int mayor = 0;

        System.out.println("Cuantos numeros quieres digiatar?: ");
        cantNum = lea.nextInt();

        for (int i = 1; i <= cantNum; i++){
            System.out.println("Ingresa un numero: ");
            num = lea.nextInt();

            if(num > mayor){
                mayor = num;
            }
        }
        return  mayor;
    }

    public static int sumar(int numOne, int numTwo){
        int resultado;
        resultado = numOne + numTwo;
        return resultado;
    }

    public static int restar(int numOne, int numTwo){
        int resultado;
        resultado = numOne - numTwo;
        return  resultado;
    }
}
