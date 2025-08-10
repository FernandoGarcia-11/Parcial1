import java.util.Scanner;

public class GeneradorDeNumeros_Escarela {

    // Procedimiento: imprime escalera ascendente
    public static void escaleraAscendente(int n) {
        for (int i = 1; i <= n; i++) imprimirLinea(i);
    }

    // Procedimiento recursivo: imprime escalera descendente
    public static void escaleraDescendenteRecursiva(int nivel) {
        if (nivel == 0) return; // Caso base
        imprimirLinea(nivel);
        escaleraDescendenteRecursiva(nivel - 1);
    }

    //Método sobrecargado: imprime línea con números
    public static void imprimirLinea(int nivel) {
        for (int i = 1; i <= nivel; i++) System.out.print(i + " ");
        System.out.println();
    }

    // Método sobrecargado: imprime línea con símbolo
    public static void imprimirLinea(int nivel, char simbolo) {
        for (int i = 1; i <= nivel; i++) System.out.print(simbolo + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el número de niveles: ");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("Error: el número debe ser ≥ 1");
        } else {
            escaleraAscendente(n);           // Ascendente
            escaleraDescendenteRecursiva(n-1); // Descendente recursivo
        }
        sc.close();
    }
}
