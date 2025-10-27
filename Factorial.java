import java.util.Scanner;

class Factorial {
  public static long factorial(int n) {
    long factorial = 1;
    for (int i=1 ; i<=n ; i++) {
      factorial = factorial * i;
    }
    return factorial;
  }

  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      int n = in.nextInt();
      int r = in.nextInt();

      long n_fact = factorial(n);
      long r_fact = factorial(r);
      long nR_fact = factorial(n - r);

      long answer = n_fact / r_fact;
      answer = answer/nR_fact;

      System.out.println(answer);
  }
}