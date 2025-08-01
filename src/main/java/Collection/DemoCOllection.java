package Collection;

import java.util.ArrayList;

public class DemoCOllection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> a = new ArrayList<Integer>();
		a.add(69);
		System.err.println(a);
		System.out.println(a.get(0));
	a.addFirst(0);
	a.add(0, null);
	System.out.println(a.remove(1));
System.out.println(a);


	}

}
