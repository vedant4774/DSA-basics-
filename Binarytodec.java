import java.util.Scanner;

class Binarytodec {
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      int n = in.nextInt();

      int power = 1;
      int sum = 0;

      while (n>0){
        int lastdigit = n%10;
        sum = sum + lastdigit * power;
        power = power * 2;
        n = n/10;
      }
      System.out.println(sum);
  }
}