public class Ecommerce {
    public static boolean  validarPeso(double peso){
        if (peso>0&&peso<=50){
            return true;
        }else {
            return false;
        }
    }
    public static double calcularTarifaBase(double peso){
        double tarifa=0;
        if (peso>=0.0&&peso<1.0){
            tarifa=5.0;
        } else if (peso>=1.0&&peso<5.0) {
            tarifa=10.0;
        }else if (peso>=5.0&&peso<20.0) {
            tarifa=20.0;
        }else if (peso>=20.0&&peso<50.0) {
            tarifa=50.0;
        }
        return tarifa;
    }
    public static double calcularRecargoDistancia(int km){
        double recargoDistancia=0;
        if (km<10){
            recargoDistancia=0;
        } else if (km<50){
            recargoDistancia = 5.0;
        }else if (km<200){
            recargoDistancia = 15.0;
        }else if (km==200) {
            recargoDistancia = 30.0;
        }
        return recargoDistancia;
    }

    public static double calcularRecargoTipo(String tipo){
        double recargoTipo=0;
        if (tipo.equalsIgnoreCase("normal")){
            recargoTipo=0;

        } else if (tipo.equalsIgnoreCase("express")) {
            recargoTipo=15;

        } else if (tipo.equalsIgnoreCase("prioritario")) {
            recargoTipo=30;
        }else {
            return 404;
        }
        return recargoTipo;
    }

    public static String generarResumen(double base, double rDistancia, double rTipo) {
        double total = base + rDistancia + rTipo;

        String separador = "";
        for (int i = 0; i < 30; i++) {
            separador += "-";
        }

        return "RESUMEN DEL ENVÍO\n" +
                separador + "\n" +
                "Tarifa base: $" + base + "\n" +
                "Recargo distancia: $" + rDistancia + "\n" +
                "Recargo tipo: $" + rTipo + "\n" +
                separador + "\n" +
                "Total final: $" + total;
    }
}
