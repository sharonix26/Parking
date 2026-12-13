import java.util.Scanner; // Import Scanner to read user input

public class Parking {

  // Constants - values that cannot be changed
  static final int LIBRE = 0;
  static final int OCUPADO = 1;

  public static void leerParking(int[][] parking, Scanner entrada) {

    // Loop through all floors, starting from index 0

    for (int planta = 0; planta < parking.length; planta++) {

      // Loop through all parking spaces on the current floor

      for (int plaza = 0; plaza < parking[planta].length; plaza++) {

        // Execute at least once before checking the condition
        do {

          // Add 1 to display numbering from 1 instead of 0
          System.out.print("Planta " + (planta + 1)
              + ", plaza " + (plaza + 1) + " (0 = libre o 1 = ocupado ): ");

          // reject input that is not an integer
          while (!entrada.hasNextInt()) {
            entrada.next();
            System.out.print("Valor incorrecto. Intreduce 0 o 1: ");
          }

          // Read user input and store it in the current parking space
          parking[planta][plaza] = entrada.nextInt();

          // Repeat if the input is neither 0 nor 1
        } while (parking[planta][plaza] != LIBRE &&
            parking[planta][plaza] != OCUPADO);

        // Valid input received - move to the next parking space
      }
    }

  }

  public static void mostrarParking(int[][] parking) {

    // Store the floor with the most free spaces
    int maxLibres = -1;
    int mejorPlanta = 0;

    // Display parking occupancy
    System.out.println("\nEstado del aparcamiento:");

    // Counters for the entire parking
    int totalLibres = 0;
    int totalOcupadas = 0;

    // Loop through all floors again
    for (int planta = 0; planta < parking.length; planta++) {

      int plazasLibres = 0; // Reset counter for each floor

      // Display current floor number
      System.out.print("Planta " + (planta + 1) + ": ");

      for (int plaza = 0; plaza < parking[planta].length; plaza++) {

        // Print all parking spaces on the same line
        System.out.print(parking[planta][plaza] + " ");

        // Count free parking spaces
        if (parking[planta][plaza] == LIBRE) {
          plazasLibres++;
          totalLibres++;
        } else {
          totalOcupadas++;
        }
      }

      // Display free spaces on the current floor
      System.out.println("| Plazas libres: " + plazasLibres);

      // Check if the current floor has more free spaces
      if (plazasLibres > maxLibres) {
        maxLibres = plazasLibres;
        mejorPlanta = planta + 1;
      }
    }

    // Display total free and occupied spaces
    System.out.println("\nTotal plazas libres: " + totalLibres);
    System.out.println("Total plazas ocupadas: " + totalOcupadas);

    // Display the floor with the most free spaces
    System.out.println("Planta con mas plazas libres: " + mejorPlanta + " (" + maxLibres + " plazas)");

  }

  public static void cuadradoMagico(Scanner entrada) {
    int n;

    // Check that the size is a positive integer
    do {
      System.out.print("\nIntroduce el tamano del cuadrado: ");

      while (!entrada.hasNextInt()) {
        entrada.next();
        System.out.print("Introduce un numero entero: ");
      }

      n = entrada.nextInt();

    } while (n <= 0);

    // Create a square matrix
    int[][] cuadrado = new int[n][n];

    // Loop through all rows
    for (int fila = 0; fila < cuadrado.length; fila++) {

      // Loop through all columns
      for (int columna = 0; columna < cuadrado[fila].length; columna++) {

        // Ask the user to enter a number
        System.out.print("Fila " + (fila + 1)
            + ", columna " + (columna + 1) + ": ");

        // Reject input that is not an integer
        while (!entrada.hasNextInt()) {
          entrada.next();
          System.out.print("Introduce un numero entero: ");
        }

        // Save the number in the matrix
        cuadrado[fila][columna] = entrada.nextInt();

      }
    }

    // Calculate the sum of the first row
    long sumaObjetivo = 0;

    for (int columna = 0; columna < n; columna++) {
      sumaObjetivo += cuadrado[0][columna];
    }
    // Assume that the square is magic
    boolean esMagico = true;

    // Check all rows and columns
    for (int i = 0; i < n; i++) {

      long sumaFila = 0;
      long sumaColumna = 0;

      for (int j = 0; j < n; j++) {

        sumaFila += cuadrado[i][j];
        sumaColumna += cuadrado[j][i];
      }

      // Check if the sums are different
      if (sumaFila != sumaObjetivo ||
          sumaColumna != sumaObjetivo) {
        esMagico = false;
      }
    }
    // Calculate the sum of both diagonals
    long diagonalPrincipal = 0;
    long diagonalSecundaria = 0;

    for (int i = 0; i < n; i++) {
      diagonalPrincipal += cuadrado[i][i];
      diagonalSecundaria += cuadrado[i][n - 1 - i];
    }

    // Check if both diagonals have the correct sum
    if (diagonalPrincipal != sumaObjetivo ||
        diagonalSecundaria != sumaObjetivo) {
      esMagico = false;
    }

    // Display the final result
    if (esMagico) {
      System.out.println("Es un cuadrado magico.");
      System.out.println("Suma magica: " + sumaObjetivo);
    } else {
      System.out.println("No es un cuadrado magico.");
    }
  }

  public static void main(String[] args) {

    Scanner entrada = new Scanner(System.in); // Read input from keyboard

    // Create a matrix with 3 floors and 5 parking spaces per floor
    int[][] parking = new int[3][4];

    leerParking(parking, entrada);
    mostrarParking(parking);
    cuadradoMagico(entrada);

    entrada.close();
  }
}