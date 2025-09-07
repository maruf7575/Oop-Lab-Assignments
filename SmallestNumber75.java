
package smallestnumber75;


public class SmallestNumber75 {

   
    public static void main(String[] args) {
     int a=15,b=7,c=75;
     System.out.println("Numbers are:"+a+","+b+","+c);
     if(a<=b&&a<=c){
         System.out.println("Smallest number is:"+a);
        
     }
     else if(b<=a&&b<=c){
         System.out.println("Smallest number is:"+b);
     }
     else{
         System.out.println("Smallest number is:"+c);
     }
    }
    
}
