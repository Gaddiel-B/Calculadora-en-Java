public class Operaciones{

public static double suma(double n1, double n2){
    return n1 + n2;
}

public static double resta(double n1, double n2){
    return n1 - n2;
}

public static double multiplica(double n1, double n2){
    return n1 * n2;
}

public static double divide(double n1, double n2){
    if (n2 == 0) {
        System.out.println("\nNo se puede dividir entre 0\n");
        return Double.NaN;
    }else{
        return n1/n2;
    }
}

public static double potencia(double n1, double n2){
    return Math.pow(n1, n2);
}

public static double raiz(double n1){
    if (n1 < 0) {
        System.out.println("\nNo se puede calcular la raíz de un número negativo\n");
        return Double.NaN;
    }
    return Math.sqrt(n1);
}
 
}