
package breakatofor;

public class BreakAtOFor {

    public static void main(String[] args) {
       for(char ch='a'; ch<='z'; ch++){
           if(ch=='o'){
               break;
           }
           System.out.println(ch+"");
       }
    }
    
}
