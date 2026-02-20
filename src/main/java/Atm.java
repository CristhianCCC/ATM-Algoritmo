import java.util.Scanner;

public class Atm {

    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);
        double saldo = 1000;
        int correctPin = 1234;
        boolean continuar = true;

        while (continuar) {
            System.out.println("Bienvenido al cajero automatico");
            System.out.println("presione la tecla enter para continuar ");
            scanner.nextLine();

            System.out.println("Inserte su tarjeta");
            boolean tarjetaInsertada = scanner.nextBoolean();

            if(!tarjetaInsertada){
                System.out.println("Inserte su tarjeta");
                continue;
            }


            System.out.println("Ingrese el monto a retirar");
            int monto = scanner.nextInt();

            if(saldo < monto){
                System.out.println("Saldo insuficiente vuelva a intentarlo ");
                continue;
            }
            System.out.println("digite su pin");

                int pin = scanner.nextInt();

            if(pin != correctPin) {
                System.out.println("Pin incorrecto, intentelo de nuevo");
                continue;
            }
            saldo -= monto;
            System.out.println("Retiro existoso");
            System.out.println("Saldo en la cuenta = " + saldo);
            System.out.println("Retire su tarjeta");
            continuar = false;
        }
        System.out.println("Fin del proceso");
        scanner.close();
    }
}
