public class TiendaCafe {
    public static void main(String[] args) {

        // Instanciación de objetos Cafe
        Cafe cafe1 = new Cafe("Café de Nariño", "Nariño", 35000, 10);
        Cafe cafe2 = new Cafe("Café de Antioquia", "Antioquia", 40000, 8);
        Cafe cafe3 = new Cafe("Café del Huila", "Huila", 38000, 12);

        // Mostrar información
        System.out.println("=== Inventario de Cafés Colombianos ===");
        cafe1.mostrarInformacion();
        cafe2.mostrarInformacion();
        cafe3.mostrarInformacion();

        // Calcular precios totales
        System.out.println("Precio total Café Nariño: " + cafe1.calcularPrecioTotal() + " COP");
        System.out.println("Precio total Café Antioquia: " + cafe2.calcularPrecioTotal() + " COP");
        System.out.println("Precio total Café Huila: " + cafe3.calcularPrecioTotal() + " COP");

        // Actualizar cantidad
        System.out.println("\nActualizando cantidad del Café de Antioquia...");
        cafe2.actualizarCantidad(5);
        cafe2.mostrarInformacion();
    }
}
