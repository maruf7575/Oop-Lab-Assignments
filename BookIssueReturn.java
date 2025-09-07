
package bookissuereturn;

class Library{
    String bookName;
    String autherName;
    int quantity;
    //constructor
    Library(String bookName, String autherName, int quantity){
        this.bookName= bookName;
        this.autherName= autherName;
        this.quantity= quantity;
    }
    //issue a book
    void issueBook(){
        if(quantity>0){
            quantity++;
            System.out.println("Issued:"+bookName);
        } else{
            System.out.println(bookName+"is not available.");
        }
    }
    void returnBook(){
        quantity++;
        System.out.println("Returned:"+bookName);
    }
    void display(){
       // System.out.println("Book:"+bookName+"|Auther:"+autherName+"|Quantity"+quantity+);
        System.out.println("Book: " + bookName + " | Author: " + autherName + " | Quantity: " + quantity); 
    }
}

public class BookIssueReturn {

   
    public static void main(String[] args) {
        Library b1 = new Library("java Basics","James Gosling",3);
        Library b2 = new Library("Python 101","Van Rossum",2);
        Library b3 = new Library("C++ concepts","Bjarne Stroustrup",1);
        b1.display();
        b2.display();
        b3.display();
        
        b1.issueBook();
        b2.issueBook();
        b3.issueBook();
        
        b1.returnBook();
        
        b1.display();
        b2.display();
        b3.display();
        
        
    }
    
}
