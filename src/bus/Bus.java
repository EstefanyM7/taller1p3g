package bus;

public class Bus {

    private int gye = 0;
    private int cuenca = 0;
    private int loja = 0;

    private double totalRecaudado = 0;

    public boolean validarBoletos(int n) {
        return n > 0 && n <= 5;
    }

    public boolean hayEspacio(String ruta, int n) {

        if (ruta.equals("QUITO - GUAYAQUIL")) {
            return (gye + n) <= 20;
        }

        if (ruta.equals("QUITO - CUENCA")) {
            return (cuenca + n) <= 20;
        }

        if (ruta.equals("QUITO - LOJA")) {
            return (loja + n) <= 20;
        }

        return false;
    }

    public double comprar(String ruta, int n) {

        double precio = 0;

        if (ruta.equals("QUITO - GUAYAQUIL")) {
            gye += n;
            precio = 10.50;
        }

        if (ruta.equals("QUITO - CUENCA")) {
            cuenca += n;
            precio = 12.75;
        }

        if (ruta.equals("QUITO - LOJA")) {
            loja += n;
            precio = 15.00;
        }

        double total = n * precio;
        totalRecaudado += total;

        return total;
    }

    public int getVendidos(String ruta) {

        if (ruta.equals("QUITO - GUAYAQUIL")) return gye;
        if (ruta.equals("QUITO - CUENCA")) return cuenca;
        if (ruta.equals("QUITO - LOJA")) return loja;

        return 0;
    }

    public double getTotalRecaudado() {
        return totalRecaudado;
    }
}
