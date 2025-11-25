package javaDaddyAssignments;

import java.util.ArrayList;
import java.util.List;

public class vowelsinName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String Name = "Madhu".toLowerCase(); 
int vowels=0;
List<Character> vow = new ArrayList<>();
for(int i=0; i<Name.length();i++) {
	char c= Name.charAt(i);
	if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
		vowels++;
		vow.add(c);
		
	}

}
System.out.println(vow);
System.out.println("The vowels count is " + vowels);

	}

}
