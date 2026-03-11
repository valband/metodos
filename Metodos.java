package metodos;


public class Metodos {

     public static double calcularPromedio(double nota1, double nota2) {
        double promedio = (nota1 + nota2) / 2;
        return promedio;
    }
    
    public static void main(String[] args) {
        double nota1 = 17.5;
        double nota2 = 20;

        double resultado = calcularPromedio(nota1, nota2);

        System.out.println("El promedio de las notas es: " + resultado);
    
    }
    
}
