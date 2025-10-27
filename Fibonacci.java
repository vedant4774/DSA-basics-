class Fibonacci {
  public static void main(String[] args) {
      int n = 10;

      int firstterm = 0;
      int secondterm = 1;

      System.out.print(firstterm + " " + secondterm + " ");
      
      n = n-2;

      while (n>0) {
        int thirdterm = firstterm + secondterm;
        System.out.print(thirdterm + " ");
        firstterm = secondterm;
        secondterm = thirdterm;
        n--;
      }
  }
}

