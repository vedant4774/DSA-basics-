import java.util.Scanner;

class Armstrorngornot {
  // function made to find the power of a^b 
  public static int powerFn(int a ,int b) {
    int answer = 1;
    for(int i=1; i<=b; i++){
      answer = answer *a;
    }
    return answer;
  }
  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
     int n = in.nextInt();
     int copyofn = n;
     int numberofdigits = 0;


     // while loop use when the problem is of digits
     while (n>0) {
      numberofdigits++;
      n= n/10;
     }

     int sum = 0;

     n = copyofn;
     while (n>0){
      int lastdigit = n%10; // give the lastdigit 
      sum = sum + powerFn(lastdigit,numberofdigits);
      n = n/10; //remove of last digit 
     }

     if (sum == copyofn) {
      System.out.println("it is an armstrong number");
     }
     else {
      System.out.println("not an armstrong number");
     }
  }
}