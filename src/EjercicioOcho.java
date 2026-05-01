import java.util.Scanner;

public class EjercicioOcho {
    public static void main(String[] args){
        Scanner lea = new Scanner(System.in);

        double horasTrabajadas, totalSalario, horasExtras, totalSalarioHorasExtras, totalSalarioHorasNormales;

        System.out.print("Ingresa las horas trabajadas esta semana: ");
        horasTrabajadas = lea.nextDouble();

        if(horasTrabajadas <= 40){
            totalSalario = horasTrabajadas * 20000;
            System.out.println("Trabajaste muy poco pa");
            System.out.println("Total a cobrar esta semana es: " + totalSalario);
        } else {
            horasExtras = horasTrabajadas - 40;
            totalSalarioHorasExtras = horasExtras * 25000;
            totalSalarioHorasNormales = 40 * 19000;
            totalSalario = totalSalarioHorasExtras + totalSalarioHorasNormales;
            System.out.println("Muy bien te fuiste explotado esta semana");
            System.out.println("Total a cobrar esta semana es: " + totalSalario);
        }
    }
}
