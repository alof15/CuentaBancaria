import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        ingreso();
        retirada();
        ClassCuenta cuenta = new ClassCuenta(0);

        enum MenuCuenta {
            Saldo, retiro, ingreso, exit
        }
        MenuCuenta menuCuenta = MenuCuenta.Saldo;
        //mostramos
        System.out.println("Seleccione lo que desea realizar" +
                "\t1. Ver saldo\n" +
                "\t2. Realizar ingreso\n" +
                "\t3. Realizar retirada\n" +
                "\t4. Salir");

        Scanner sc = new Scanner(System.in);


        System.out.println("Seleccione la accion a realizar");
        int userInput = -1;
        while (userInput != 4) {
            switch (MenuCuenta.values()[userInput - 1]) {
                case Saldo:
                    System.out.println("saldo" + cuenta);
                    break;

                case retiro:

                    if (retirada() <= 0.0) {
                        System.err.println("Su saldo no puede ser menor a 0");
                    } else {
                        System.out.println("Operacion realizada con exito");
                    }
                    System.out.println("r");
            }


        }
    }

    private static void ingreso() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Indique la cantidad que desa ingresar ");
        double ingreso = sc.nextDouble();
    }

    private static void retirada() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Indique la cantidad que desa retirar ");
        double retirada = sc.nextDouble();
    }
}
