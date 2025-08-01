package BookeReg;

import java.util.HashMap;
import java.util.Scanner;

public class Bookreg {
private HashMap<String,Book > h = new HashMap<String, Book>();
Scanner san = new Scanner(System.in);
 public void addBook() {
	
		System.out.print("Enter Book ISBN: ");
		 String bKIsbn = san.nextLine();

		 System.out.print("Enter Author Name: ");
		 String author = san.nextLine();

		 System.out.print("Enter Book Title: ");
		 String title = san.nextLine();

		 System.out.print("Enter Year of Publication: ");
		 String yearpub = san.nextLine();
		 Book b = new Book(bKIsbn, author, title, yearpub);
		 if(!h.containsKey(b)) {
			 h.put(bKIsbn, b);
		 }
		 else {
			 System.out.println(" Book Alreday Exists");
		 }
	 }
	
	
  
	 
 }
 
 public void remove(String isbn) {
	 if(h.containsKey(isbn)) {
    	 h.remove(isbn);
    	 System.out.println(" kicked out");
     }
     else {
    	 System.out.println(" no Book  Exists");
     }
   	 
	 
	 
 }
 
 public Book Find(String i) {
	
	 return h.get(i);
	
	 
	 
	 
 }
 
 public void PrintAll() {
	 System.out.println(h);
	 
 }
     
 
}
