import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class CarreraCaballos {

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Uso: CarreraCaballos <numeroCaballos> <distancia>");
            return;
        }

        int numeroCaballos;
        int distancia;

        try {
            numeroCaballos = Integer.parseInt(args[0]);
            distancia = Integer.parseInt(args[1]);
        } catch (NumberFormatException e) {
            System.out.println("Error: los argumentos deben ser numeros enteros.");
            return;
        }

        if (numeroCaballos <= 0 || distancia <= 0) {
            System.out.println("Error: el numero de caballos y la distancia deben ser mayores que cero.");
            return;
        }

        System.out.println("=== Datos de entrada ===");
        System.out.println("Caballos participantes: " + numeroCaballos);
        System.out.println("Distancia a recorrer: " + distancia + " metros");
        System.out.println();
        System.out.println("=== Seguimiento de la carrera ===");

        List<Caballo> caballos = crearCaballos(numeroCaballos, distancia);
        List<Thread> hilos = crearHilos(caballos);
        hilos.forEach(Thread::start);
        esperarFinCarrera(hilos);

        System.out.println();
        System.out.println("=== Resultado de cada caballo ===");
        for (Caballo caballo : caballos) {
            System.out.println(caballo.resumen());
        }

        System.out.println();
        System.out.println("=== Orden de llegada por numero de saltos ===");
        caballos.stream()
                .sorted(Comparator.comparingInt(Caballo::getSaltos).thenComparingInt(Caballo::getNumero))
                .forEach(caballo -> System.out.println(caballo.resumenOrdenado()));
    }

    private static List<Caballo> crearCaballos(int numeroCaballos, int distancia) {
        List<Caballo> caballos = new ArrayList<>();

        for (int i = 1; i <= numeroCaballos; i++) {
            caballos.add(new Caballo(i, distancia));
        }

        return caballos;
    }

    private static List<Thread> crearHilos(List<Caballo> caballos) {
        List<Thread> hilos = new ArrayList<>();

        for (Caballo caballo : caballos) {
            hilos.add(new Thread(caballo, "Caballo " + caballo.getNumero()));
        }

        return hilos;
    }

    private static void esperarFinCarrera(List<Thread> hilos) {
        for (Thread hilo : hilos) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("La carrera ha sido interrumpida.");
                return;
            }
        }
    }

    private static class Caballo implements Runnable {
        private final int numero;
        private final int distanciaObjetivo;
        private int metrosRecorridos;
        private int saltos;

        Caballo(int numero, int distanciaObjetivo) {
            this.numero = numero;
            this.distanciaObjetivo = distanciaObjetivo;
        }

        @Override
        public void run() {
            while (metrosRecorridos < distanciaObjetivo) {
                int avance = ThreadLocalRandom.current().nextInt(1, 6);
                metrosRecorridos += avance;
                saltos++;

                escribirSalto(avance);
                esperarUnSegundo();
            }
        }

        int getNumero() {
            return numero;
        }

        int getSaltos() {
            return saltos;
        }

        String resumen() {
            return "Caballo " + numero + ": " + metrosRecorridos + " metros recorridos, "
                    + saltos + " saltos.";
        }

        String resumenOrdenado() {
            return "Caballo " + numero + " - " + saltos + " saltos, "
                    + metrosRecorridos + " metros recorridos.";
        }

        private void escribirSalto(int avance) {
            synchronized (System.out) {
                System.out.println("Caballo " + numero + " avanza " + avance
                        + " metros. Total: " + metrosRecorridos + "/" + distanciaObjetivo + " metros.");
            }
        }

        private void esperarUnSegundo() {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
