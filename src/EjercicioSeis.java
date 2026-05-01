import java.util.Scanner;

public class EjercicioSeis {
    public static void main(String[] args){
        Scanner lea = new Scanner(System.in);
        int precioVenta;
        double precioTotal;

        System.out.print("Ingresa el valor de tu compra: ");
        precioVenta = lea.nextInt();

        if(precioVenta > 300){
            precioTotal = precioVenta * 0.80;
            System.out.println("El precio total a pagar por tu compra es de: " + precioTotal);
        } else {
            System.out.println("No tienes descuento pa por feo... pobre");
            System.out.println("Total a pagar: " + precioVenta);
        }

    }
}
