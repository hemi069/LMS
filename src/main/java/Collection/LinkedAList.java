package Collection;

import java.util.LinkedList;

public class LinkedAList {
public static void main(String[] arf) {
	LinkedList <String> a = new <String>LinkedList();
	a.add("vneku");
	
	a.add(1, null);
	System.out.println(a);
	a.set(1, "foh");
	System.err.println(a);
	a.add("2");
	System.out.println(a);
	a.remove(1);
	System.out.println(a);
	
	
}
}
