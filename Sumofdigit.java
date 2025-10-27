import java.util.Scanner;

class Sumofdigit {
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      int n = in.nextInt();

      //for (int i = 1; i <= n ; i=i+1) {

     // int x = i;
      int sum = 0;

      while (n>0) {
        int lastdigit = n%10;
        sum = sum + lastdigit;
        n = n/10;
      }

   //   while (x>0) {
     //   int lastdigit = x%10;
       // sum = sum + lastdigit;
        //x = x/10;
    //  }
      System.out.println(sum);
    //  System.out.println(i + "-->" + sum);
      }
  }
