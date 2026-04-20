import java.util.Scanner;
public class PruebaFecha {
    public static void main(String[] args) {

        Fecha miFecha = new Fecha(5, 14, 2025);

        System.out.print("La fecha inicial es: ");
        miFecha.mostrarFecha();

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el mes: ");
        int elMes = entrada.nextInt();
        miFecha.setMes(elMes);

        System.out.print("Ingrese el día: ");
        int elDia = entrada.nextInt();
        miFecha.setDia(elDia);

        System.out.print("Ingrese el año: ");
        int elAño = entrada.nextInt();
        miFecha.setAño(elAño);

        System.out.print("La nueva fecha es: ");
        miFecha.mostrarFecha();
    }
}
