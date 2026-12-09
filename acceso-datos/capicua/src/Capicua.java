import java.util.Scanner;

public class Capicua {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextLine()) {
            System.err.println("No se ha introducido ningun dato.");
            return;
        }

        String entrada = scanner.nextLine().trim();

        if (entrada.isEmpty()) {
            System.err.println("No se ha introducido ningun dato.");
            return;
        }

        if (!entrada.matches("\\d+")) {
            System.err.println("La entrada no es un numero entero positivo.");
            return;
        }

        if (esCapicua(entrada)) {
            System.out.println("El numero " + entrada + " es capicua.");
        } else {
            System.out.println("El numero " + entrada + " no es capicua.");
        }
    }

    private static boolean esCapicua(String numero) {
        int izquierda = 0;
        int derecha = numero.length() - 1;

        while (izquierda < derecha) {
            if (numero.charAt(izquierda) != numero.charAt(derecha)) {
                return false;
            }
            izquierda++;
            derecha--;
        }

        return true;
    }
}
