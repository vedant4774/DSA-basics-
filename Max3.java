import  java.util.Scanner;

class Max3 {
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);

       int a = in.nextInt();
       int b = in.nextInt();
       int c = in.nextInt();

       if (a>=b && a>=c) {
        System.out.println(a + "is maximum");
       }
       else if (b>=a && b>=c) {
           System.out.println(b + "is maximum");
       }
       else {
        System.out.println(c + "is maximum");
       }
  }
}