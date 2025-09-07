
package gcdlcm;


public class GCDLCM {

    public static void main(String[] args) {
      int a = 12, b = 16;
      int gcd = 1;
      for(int i= 1; i<= a && i<= b; i++){
         if (a % i == 0 && b % i == 0) {
                gcd = i;
            }
      }
      int icm = (a*b) / gcd;
      
      System.out.println("Number:"+a+"and"+b);
      System.out.println("GCD = "+gcd);
      System.out.println("LCM = "+icm);
    }
    
}
