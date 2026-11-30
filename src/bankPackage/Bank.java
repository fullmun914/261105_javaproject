package bankPackage;

import java.util.Map;
import java.util.TreeMap;

public class Bank {

	
	Map<Integer,String> bank = new TreeMap<>();
	static int index=3000;
	
	public Bank() {
		bank.put(1000,"우리은행");
		bank.put(2000,"신한은행");
	}
	
	public Bank(String s) {
		bank.put(index,s);
		index+=1000;
	}

	public void addBank(String s) {
		bank.put(index,s);
		index+=1000;
	}
	public void prnBank() {
		for(Integer i : bank.keySet()) {
			System.out.print((i/1000)+"."+bank.get(i)+"\t");
		}
		System.out.println();
	}

	public Map<Integer, String> getBank() {
		return bank;
	}

	public void setBank(Map<Integer, String> bank) {
		this.bank = bank;
	}

	public static int getIndex() {
		return index;
	}

	public static void setIndex(int index) {
		Bank.index = index;
	}

	@Override
	public String toString() {
		return "Bank [bank=" + bank + "]";
	}

}
