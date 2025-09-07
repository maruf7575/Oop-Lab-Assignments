
package armstrong;


public class Armstrong {

   
    public static void main(String[] args) {
       int num = 153;
       int original = num, sum = 0;
       while(num>0){
           int digit = num % 10;
           sum+=digit*digit;
           num/=10;
       }
       if(sum== original){
           System.out.println(original+"Is a Armstrong number.");
           
       }
       else{
           System.out.println(original+"Is not an Armstrong Number.");
       }
    }
    
}
