public class MainCoche {
    public static void main(String[] args) {
        // Creo un coche con el constructor con parámetros
        Coche coche1 = new Coche("Toyota", "Corolla", 2020);

        System.out.println("Información del coche 1:");
        coche1.mostrarInformacion();

        // Creo un coche con el constructor vacío y usar setters
        Coche coche2 = new Coche();
        coche2.setMarca("Ford");
        coche2.setModelo("Model T");
        coche2.setAnio(1885); // Año inválido -> se corregirá a 1886 automáticamente

        System.out.println("\nInformación del coche 2:");
        coche2.mostrarInformacion();

        // toString
        System.out.println("\nMostrando con toString():");
        System.out.println(coche1);
        System.out.println(coche2);
    }
}
