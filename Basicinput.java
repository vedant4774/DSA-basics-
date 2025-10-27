import java.util.Scanner;


class Basicinput {
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      char ch = in.next().charAt(0);
      int a = in.nextInt();
      float f = in.nextFloat();

      System.out.println(ch);
      System.out.println(a);
      System.out.println(f);
      
  }
}