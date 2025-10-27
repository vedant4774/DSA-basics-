import java.util.Scanner;

class Palindromeornot {
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      int n = in.nextInt();
      int rev = 0;
      int x = n;

      while (x>0) {
        int lastdigit = x%10;
        rev = rev * 10 + lastdigit;
        x = x/10;
      }

      if (n == rev) {
        System.out.println("it is a palindrome");
      }
      else {
        System.out.println("not a palindrome");
      }
  }
}