public class Operaciones{

private double n1;
private double n2;

public Operaciones(double n1, double n2){
    this.n1 = n1;
    this.n2 = n2;
}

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
        System.out.println("No se puede dividir entre 0");
        return 0;
    }else{
        return n1/n2;
    }
}

public static double potencia(double n1, double n2){
    return Math.pow(n1, n2);
}

public static double raiz(double n1){
    return Math.sqrt(n1);
}

@Override
public String toString() {
    return "";
}




 
}