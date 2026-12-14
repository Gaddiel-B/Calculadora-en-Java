import java.util.InputMismatchException;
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
            try {
        System.out.println("Introduce una opción: " + "\n1.SUMAR" + "\n2.RESTAR" + "\n3.MULTIPLICAR" + "\n4.DIVIDIR" + "\n5.POTENCIAR" + "\n6.RAIZ" + "\n7.Salir\n");
        System.out.print("Opcion:");
        op = sc.nextInt();

        switch (op) {
            case 1:
                System.out.println("SUMAR");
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
                System.out.println("RESTAR");
                System.out.print("Introduce el primer número: ");
                n1 = sc.nextDouble();
                sc.nextLine();

                System.out.print("Introduce el segundo número: ");
                n2 = sc.nextDouble();
                sc.nextLine();   
                
                res=Operaciones.resta(n1, n2);
                System.out.println(res);
                break;

            case 3:
                System.out.println("MULTIPLICAR");
                System.out.print("Introduce el primer número: ");
                n1 = sc.nextDouble();
                sc.nextLine();

                System.out.print("Introduce el segundo número: ");
                n2 = sc.nextDouble();
                sc.nextLine();     
                
                res = Operaciones.multiplica(n1, n2);
                System.out.println(res);
                break;

            case 4:
                System.out.println("DIVIDIR");
                System.out.print("Introduce el primer número: ");
                n1 = sc.nextDouble();
                sc.nextLine();

                System.out.print("Introduce el segundo número: ");
                n2 = sc.nextDouble();
                sc.nextLine();     
                
                res = Operaciones.divide(n1, n2);
                System.out.println(res);
                break;

            case 5:
                System.out.println("POTENCIAR");
                System.out.print("Introduce el primer número: ");
                n1 = sc.nextDouble();
                sc.nextLine();

                System.out.print("Introduce el segundo número: ");
                n2 = sc.nextDouble();
                sc.nextLine();    
                
                res = Operaciones.potencia(n1, n2);
                System.out.println(res);
                break;

            case 6:
                System.out.println("RAIZ");
                System.out.print("Introduce el número: ");
                n1 = sc.nextDouble();
                sc.nextLine();    
                
                res = Operaciones.raiz(n1);
                System.out.println(res);
                break;

            case 7:
                System.out.println("Saliendo del programa...");
                break;

            default:
                System.out.println("\nOpcion No valida\n");
                break;
        }
    }catch (InputMismatchException e){
        System.out.println("\nEntrada no valida: debes introducir un número\n");
        sc.nextLine();
    }
    }

        sc.close();
        System.out.println("Programa finalizado.");
    }
}

        
