package bankPackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Bank {

	
	List<String> bank = new ArrayList<>();
	static int index=1;
	
	public Bank() {
		bank.add("우리은행");
		bank.add("신한은행");
	}
	
	public void addBank(String s) {
		bank.add(s);
	}
	public void prnBank() {
		for(String i : bank) {
			System.out.print(index+". "+i+"\t");
			index++;
		}
		System.out.println();
		index=1;
	}

}
