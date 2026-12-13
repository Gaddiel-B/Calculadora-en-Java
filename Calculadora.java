import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        double n1;
        double n2;
        int op = -1;
        double res;
        System.out.println("Calculadora en Java - inicio");

        Scanner sc = new Scanner(System.in);

    while (op != 7) {
        System.out.print("Introduce una opción: ");
        op = sc.nextInt();

        switch (op) {
            case 1:
                System.out.print("Introduce el primer número: ");
                n1 = sc.nextDouble();
                sc.nextLine();

                System.out.print("Introduce el segundo número: ");
                n2 = sc.nextDouble();
                sc.nextLine();

                res = Operaciones.suma(n1, n2);
                System.out.println(res);
                
                break;

            case 2:
                System.out.print("Introduce el primer número: ");
                n1 = sc.nextDouble();
                sc.nextLine();

                System.out.print("Introduce el segundo número: ");
                n2 = sc.nextDouble();
                sc.nextLine();                
                break;

            case 3:
                System.out.print("Introduce el primer número: ");
                n1 = sc.nextDouble();
                sc.nextLine();

                System.out.print("Introduce el segundo número: ");
                n2 = sc.nextDouble();
                sc.nextLine();                
                break;

            case 4:
                System.out.print("Introduce el primer número: ");
                n1 = sc.nextDouble();
                sc.nextLine();

                System.out.print("Introduce el segundo número: ");
                n2 = sc.nextDouble();
                sc.nextLine();                
                break;

            case 5:
                System.out.print("Introduce el primer número: ");
                n1 = sc.nextDouble();
                sc.nextLine();

                System.out.print("Introduce el segundo número: ");
                n2 = sc.nextDouble();
                sc.nextLine();                
                break;

            case 6:
                System.out.print("Introduce el primer número: ");
                n1 = sc.nextDouble();
                sc.nextLine();            
                break;

            case 7:
                System.out.println("Saliendo del programa...");
                break;

            default:
                System.out.println("Opcion No valida");
                break;
        }

        sc.close();
        System.out.println("Programa finalizado.");

    }
    }
}

        
