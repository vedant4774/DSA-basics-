import java.util.Scanner;

public class Input {
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      System.out.print("enter a number:");
      int a = in.nextInt();
      System.err.println("the number is:" + a);
  }
}