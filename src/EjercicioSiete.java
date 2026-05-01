import java.util.Scanner;

public class EjercicioSiete {
    public static void main(String[] args){
        Scanner lea = new Scanner(System.in);
        double horasTrabajadas, totalSalario;

        System.out.print("Ingresa tus horas trabajadas: ");
        horasTrabajadas = lea.nextDouble();

        if(horasTrabajadas <= 40){
            totalSalario = horasTrabajadas * 7000;
            System.out.println("Trabajaste muy poco");
            System.out.println("Tu salario a cobrar esta semana es: " + totalSalario);
        } else {
            totalSalario = horasTrabajadas * 8000;
            System.out.println("TU salario a cobrar esta semana es: " + totalSalario);
        }
    }
}
