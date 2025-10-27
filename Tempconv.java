import java.util.Scanner;

class Tempconv {
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      double tempinfeh = in.nextDouble();

      double tempincel = ((tempinfeh - 32) * 5.0) / 9.0 ;
      System.out.println("tempincel = " + tempincel);
  }
}
