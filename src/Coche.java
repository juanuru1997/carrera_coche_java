public class Coche {

    private String marca;
    private String modelo;
    private int cv;
    private int cc;
    private String matricula;
    private double velocidad;      // km/h
    private double kmRecorridos;   // km

    public Coche(String marca, String modelo, int cv, int cc, String matricula) {
        this.marca = marca;
        this.modelo = modelo;
        this.cv = cv;
        this.cc = cc;
        this.matricula = matricula;
        this.velocidad = 0.0;
        this.kmRecorridos = 0.0;
    }

    /**
     *
     * @param velocidadIndicada velocidad máxima que quiere sumar (parámetro)
     */
    public void acelerar(double velocidadIndicada) {
        double objetivo = Math.max(velocidadIndicada, 10);

        double incremento;

        if (cv < 100) {
            incremento = Math.random() * objetivo;
        } else {
            incremento = (Math.random() * (objetivo - 10)) + 10;
        }

        if (incremento < 10) {
            incremento = 10;
        }

        velocidad += incremento;
        kmRecorridos += incremento * 0.5;
    }

    public void mostrarDatos() {
        System.out.println("----- DATOS DEL COCHE -----");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("CV: " + cv);
        System.out.println("CC: " + cc);
        System.out.println("Matrícula: " + matricula);
        System.out.printf("Velocidad: %.2f km/h%n", velocidad);
        System.out.printf("KM recorridos: %.2f km%n", kmRecorridos);
        System.out.println("---------------------------");
    }

    public String getMatricula() {
        return matricula;
    }

    public double getKmRecorridos() {
        return kmRecorridos;
    }

    public double getVelocidad() {
        return velocidad;
    }
}
