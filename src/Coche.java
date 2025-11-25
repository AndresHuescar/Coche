public class Coche {
    // Atributos privados (encapsulamiento)
    private String marca;
    private String modelo;
    private int anio;

    // Constructor
    public Coche(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        setAnio(anio); // Uso el metodo setAnio() para comprobar que el año sea válido
    }

    // Constructor vacío
    public Coche() {
    }

    // Getter y Setter de marca
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }

    // Getter y Setter de modelo
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    // Getter y Setter de año (con validación)
    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if (anio >= 1886) {
            this.anio = anio;
        } else {
            System.out.println("Año no válido. Se establece en 1886 por defecto.");
            this.anio = 1886;
        }
    }

    // Mostrar la información del coche
    public void mostrarInformacion() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + anio);
    }

    // toString
    @Override
    public String toString() {
        return "Coche [Marca=" + marca + ", Modelo=" + modelo + ", Año=" + anio + "]";
    }
}
