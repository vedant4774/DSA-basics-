import java.util.Scanner;


class Twonumcalc {
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      System.out.println("enter two numbers:");
      int a = in.nextInt();
      int b = in.nextInt();

      

      System.out.println(a+b);
      System.out.println(a-b);
      System.out.println(a*b);
      System.out.println(a/b);
      System.out.println(a%b);



  }
}