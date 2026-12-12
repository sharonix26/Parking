import java.util.Scanner;

public class Parking {
  public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);

    final int LIBRE = 0;
    final int OCUPADO = 1;

    int[][] parking = new int[3][5];

      for (int planta = 0; planta < parking.length; planta++) {
        for (int plaza = 0; plaza < parking[planta].length; plaza++) {

          System.out.println(parking[planta][plaza]);


        }
      }

  }
}