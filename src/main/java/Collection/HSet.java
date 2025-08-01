package Collection;

import java.util.HashSet;

public class HSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet<Integer> h = new HashSet<Integer>();
		h.add(1);
		h.add(2);
		h.add(3);
		h.add(4);
		h.add(null);
		h.add(3);
		
		System.err.println(h);
		System.err.println(h.getClass());

	}

}
