
package theoddlanternparade;

public class TheOddLanternParade {

    public static void main(String[] args) {
       int n=10;
       int sum=0;
       System.out.println("First"+n+"odd numbers:");
       for(int i= 1, count=0;count<n;i+=2,count++){
           System.out.println(i+"");
           sum+=i;
       }
       System.out.println("\nsum of odd number:"+sum);
    }
    
}
