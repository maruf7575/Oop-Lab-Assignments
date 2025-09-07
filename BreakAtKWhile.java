
package breakatkwhile;


public class BreakAtKWhile {

 
    public static void main(String[] args) {
        char ch = 'a';
        
        while(ch <= 'z'){
            if(ch == 'k'){
                break;
            }
            System.out.println(ch+"");
            ch++;
        }
    }
    
}
