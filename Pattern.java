import java.util.Scanner;

class Pattern {
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      int n = in.nextInt();
      //int number = 5;

      //upper part
      for (int i=1; i<=n ; i++) {
        for (int j=1 ; j<=i ; j++) {
          //System.out.print(Number);
          System.out.print(j + " ");
        }
        //number--;
        
        System.out.println();
      }

      //lower part 
      for (int i=n-1 ; i>=1 ; i--){
        for (int j=1 ; j<=i ; j++){
          System.out.print(j + " ");
        }
        System.out.println(); 
      }
  }
}