import java.util.Scanner;

public class Funcarmstrong {
  public static boolean isArmstrong(int n) {
    int copy = n;
    int sum = 0;
    while (n>0) {
      int lastdigit = n%10;
      sum = sum + lastdigit*lastdigit*lastdigit;
      n = n/10;
    }
    if (sum == copy) {
      return true;
    }
    else {
      return false;
    }
  }
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      int n = in.nextInt();

      for (int i=1 ; i<=n ; i++) {
        if (isArmstrong(i) == true) {
          System.out.println(i);
        }
      }
  }
}