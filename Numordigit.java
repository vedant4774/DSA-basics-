import java.util.Scanner;

class Numordigit {
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      char ch = in.next().charAt(0);

      int value = ch; // typecasting 'A' -> 65, 'Z' -> 90
      // 'a' -> 97, 'z' -> '122'

      if ((value >= 65 && value <= 90) || (value >= 97 && value <= 122)) {
        System.out.println("it is an alphabet");
      }
      else {
        System.out.println("it is a digit");
      }
  }
}