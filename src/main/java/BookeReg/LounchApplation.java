package BookeReg;

import java.util.Scanner;

public class LounchApplation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Bookreg a = new Bookreg();
		
		
		
		Scanner scanner = new Scanner(System.in);
    	boolean flag = true;
    	while(flag) {
    		System.out.println("Add for 1 ");
//            String name = scanner.nextLine();
//    	a.add(1);
    	
    	System.out.println("Search  for 2 ");
    	//a.Search(1);
    	
    	System.out.println("Dispaly for 3 ");
    	System.out.println("remove for 4 ");
    	
    	System.out.println("end for 5 ");
    	int num = scanner.nextInt();
    	scanner.nextLine();
    	if(num==1) {
    		System.out.println(" Enter the ID ");
    		a.addBook();
//    		a.add(scanner.nextInt());
    	}
    	else if(num==2) {
    		System.out.println(" Enter search  ID ");
    		
    		 System.out.println(a.Find(scanner.nextLine()));
	
    		//scanner.nextLine();
    		
    	}
    	else if(num==3) {
    		a.PrintAll();
    	}
    	else if(num==4) {
    		System.out.println(" Enter remove  ID ");
    		a.remove(scanner.nextLine());
    		//scanner.nextLine();
    	}
    	else {
    		flag =false;
    	}

	}

}
}
