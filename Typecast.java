class Typecast {
  public static void main(String[] args) {
    // implicit type casting exmaple (by default)
      int a = 5;
      long b = a;

      float c = 7.25f;
      double d = c;
      
    // explicit type casting example  (forced)
      long x = 10000;
      int y = (int)x;
      
      double z = 1.45358;
      int u = (int)z;


      System.out.println(b);
      System.out.println(d);
      System.out.println(y);
      System.out.println(u);
  }
}