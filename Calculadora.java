import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        double n1;
        double n2;
        System.out.println("Calculadora en Java - inicio");

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el primer número: ");
        n1 = sc.nextDouble();
        sc.nextLine();

        System.out.print("Introduce el segundo número: ");
        n2 = sc.nextDouble();
        sc.nextLine();

        double res;
        res = Operaciones.suma(n1, n2);
        
        System.out.println(res);
    }
}