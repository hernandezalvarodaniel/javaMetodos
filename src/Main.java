import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double peso;
        do {
            System.out.println("Ingresa el peso, debe ser mayor a cero y menor o igual a 50 kg:");
            peso= sc.nextDouble();

        }while (! Ecommerce.validarPeso(peso));
        System.out.println("Ingresa la distancia:");
        int distancia =sc.nextInt();
        sc.nextLine();
        String tipo;
        double recargoTipo;
        do {
            System.out.println("Escribe el tipo de envío (normal/express/prioritario):");
            tipo=sc.nextLine();
            recargoTipo=Ecommerce.calcularRecargoTipo(tipo);
        }while(recargoTipo==404);

        double base = Ecommerce.calcularTarifaBase(peso);
        double rDistancia = Ecommerce.calcularRecargoDistancia(distancia);

        String resumen = Ecommerce.generarResumen(base, rDistancia, recargoTipo);

        System.out.println("\n" + resumen);

        
    }
}