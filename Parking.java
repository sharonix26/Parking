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

  public static void main(String[] args) {

    Scanner entrada = new Scanner(System.in); // Read input from keyboard

    // Create a matrix with 3 floors and 5 parking spaces per floor
    int[][] parking = new int[3][5];

    leerParking(parking, entrada);
    mostrarParking(parking);

    entrada.close();
  }
}