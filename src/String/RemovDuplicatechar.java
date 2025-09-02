package String;

import java.util.HashSet;
import java.util.Set;

public class RemovDuplicatechar {

	public static void main(String[] args) {
		
		String str = "ZeennsarTechZenn";
		
		Set<Character> S = new HashSet<Character>();
		StringBuffer SB = new StringBuffer();
		
		for(int i=0 ;i<str.length() ;i++)
		{
			Character c =str.charAt(i);
			
			if(!S.contains(c)) {
				
				S.add(c);
				SB.append(c);
				}
		}
		System.out.println("After remvoing duplicate -->"+SB);
	}

}
