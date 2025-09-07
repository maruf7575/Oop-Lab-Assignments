
package breakatkdowhile;

public class BreakAtKDoWhile {

    public static void main(String[] args) {
      char ch= 'a';
      do{
          if(ch=='k'){
              break;
          }
          System.out.println(ch+"");
          ch++;
      }
      while(ch <= 'z');
    }
    
}
