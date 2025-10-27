import java.util.Scanner;

class Areaandperi {
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      int l = in.nextInt();
      int b = in.nextInt();

      int area = l * b;
      int perimeter = 2 * (l + b);

      System.out.println("area =" + " " + area);
      System.out.println("perimeter =" + " " + perimeter);
  }
}