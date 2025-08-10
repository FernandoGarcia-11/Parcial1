import java.util.Scanner;

public class ControlDeTemperaturasDiarias {

    // Procedimiento: muestra todas las temperaturas
    public static void mostrarTemperaturas(double[] temps) {
        System.out.println("\nTemperaturas registradas:");
        for (int i = 0; i < temps.length; i++) {
            System.out.println("Día " + (i + 1) + ": " + temps[i] + "°C");
        }
    }

    // Función: retorna la temperatura máxima
    public static double obtenerMaxima(double[] temps) {
        double max = temps[0];
        for (double t : temps) if (t > max) max = t;
        return max;
    }

    // Método sobrecargado: mostrar máxima sin día
    public static void mostrarMaxima(double temp) {
        System.out.println("Temperatura máxima: " + temp + "°C");
    }

    // Método sobrecargado: mostrar máxima con día
    public static void mostrarMaxima(double temp, String dia) {
        System.out.println("Temperatura máxima: " + temp + "°C (" + dia + ")");
    }

    // Función recursiva: suma total de temperaturas
    public static double sumaRecursiva(double[] temps, int i) {
        return (i == temps.length) ? 0 : temps[i] + sumaRecursiva(temps, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] temps = new double[7]; // Arreglo para 7 días
        String[] dias = {"Lunes","Martes","Miércoles","Jueves","Viernes","Sábado","Domingo"};
        boolean datos = false;
        int op;

        do {
            // Menú principal
            System.out.println("\n=== Control de Temperaturas ===");
            System.out.println("1. Ingresar temperaturas");
            System.out.println("2. Mostrar todas");
            System.out.println("3. Mostrar máxima");
            System.out.println("4. Suma total (recursiva)");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            op = sc.nextInt();

            switch (op) {
                case 1: // Ingresar temperaturas
                    for (int i = 0; i < temps.length; i++) {
                        System.out.print("Temperatura de " + dias[i] + ": ");
                        temps[i] = sc.nextDouble();
                    }
                    datos = true;
                    break;
                case 2: // Mostrar todas
                    if (datos) mostrarTemperaturas(temps);
                    else System.out.println("Ingrese temperaturas primero.");
                    break;
                case 3: // Mostrar máxima
                    if (datos) {
                        double max = obtenerMaxima(temps);
                        String diaMax = dias[0];
                        for (int i = 0; i < temps.length; i++)
                            if (temps[i] == max) { diaMax = dias[i]; break; }
                        mostrarMaxima(max);
                        mostrarMaxima(max, diaMax);
                    } else System.out.println("Ingrese temperaturas primero.");
                    break;
                case 4: // Suma total recursiva
                    if (datos) System.out.println("Suma total: " + sumaRecursiva(temps, 0) + "°C");
                    else System.out.println("Ingrese temperaturas primero.");
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (op != 5);

        sc.close();
    }
}
