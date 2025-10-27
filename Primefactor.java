import java.util.Scanner;

class Primefactor {

  public static boolean isPrime(int n){
    int count = 0;
    for (int i=1; i<=n ; i++) {
      if (n%i == 0){
        count++;
      }
    }
    if(count == 2){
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
        if(n%i == 0 && isPrime(i) == true){
          System.out.println(i + "");
        }
      }
  }
}