import java.util.Scanner;

// Algoritmo que les tres numeros distintos y diga cual es el mayor

public class EjercicioTres {
    public static void main(String[] args){
        Scanner lea = new Scanner(System.in);
        int numOne, numTwo, numThree, mayor, medio;
        System.out.println("Ingresa un numero: ");
        numOne = lea.nextInt();

        System.out.println("Ingresa el segundo un numero: ");
        numTwo = lea.nextInt();

        System.out.println("Ingresa el tercer un numero: ");
        numThree = lea.nextInt();

        if(numOne > numTwo) {
            mayor = numOne;
        } else {
            mayor = numTwo;
        }

        if(numTwo > numThree){
            medio = numTwo;
        } else {
            medio = numThree;
        }

        if(mayor > medio){
            System.out.println("El numero mayor es " + mayor);
        } else {
            System.out.println("El numero mayor es " + medio);
        }
    }
}
