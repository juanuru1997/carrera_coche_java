public class Entrada {

    public static void main(String[] args) {

        Coche c1 = new Coche("Toyota", "Yaris", 95, 998, "1234-ABC");
        Coche c2 = new Coche("BMW", "320i", 184, 1998, "5678-DEF");


        Carrera carrera = new Carrera(20, 5, 30);

        carrera.setParticipante1(c1);
        carrera.setParticipante2(c2);

        carrera.iniciarCarrera();
    }
}
