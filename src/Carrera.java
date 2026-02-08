public class Carrera {

    private Coche participante1;
    private Coche participante2;
    private Coche ganador; // inicialmente vacío (null)
    private double kmTotales;
    private int numVueltas;

    private double velocidadIndicadaPorVuelta;

    public Carrera(double kmTotales, int numVueltas, double velocidadIndicadaPorVuelta) {
        this.kmTotales = kmTotales;
        this.numVueltas = numVueltas;
        this.velocidadIndicadaPorVuelta = velocidadIndicadaPorVuelta;
        this.ganador = null;
    }

    public void setParticipante1(Coche participante1) {
        this.participante1 = participante1;
    }

    public void setParticipante2(Coche participante2) {
        this.participante2 = participante2;
    }

    public void iniciarCarrera() {
        if (participante1 == null || participante2 == null) {
            System.out.println("ERROR: Debes asociar dos coches a la carrera antes de iniciarla.");
            return;
        }

        System.out.println("=== PARTICIPANTES ===");
        participante1.mostrarDatos();
        participante2.mostrarDatos();

        int vueltasRealizadas = 0;

        for (int i = 0; i < numVueltas; i++) {
            vuelta();
            vueltasRealizadas++;
        }

        while (participante1.getKmRecorridos() < kmTotales && participante2.getKmRecorridos() < kmTotales) {
            vuelta();
            vueltasRealizadas++;
        }

        if (participante1.getKmRecorridos() > participante2.getKmRecorridos()) {
            ganador = participante1;
        } else if (participante2.getKmRecorridos() > participante1.getKmRecorridos()) {
            ganador = participante2;
        } else {
            ganador = (participante1.getVelocidad() >= participante2.getVelocidad()) ? participante1 : participante2;
        }

        System.out.println("\n=== RESULTADO ===");
        System.out.println("Vueltas realizadas (incluyendo extras): " + vueltasRealizadas);
        System.out.printf("KM %s: %.2f%n", participante1.getMatricula(), participante1.getKmRecorridos());
        System.out.printf("KM %s: %.2f%n", participante2.getMatricula(), participante2.getKmRecorridos());
        System.out.println("El ganador ha sido el coche con matrícula " + ganador.getMatricula());
    }

    private void vuelta() {
        participante1.acelerar(velocidadIndicadaPorVuelta);
        participante2.acelerar(velocidadIndicadaPorVuelta);
    }
}
