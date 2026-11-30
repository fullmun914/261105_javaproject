package bankPackage;

import java.util.HashMap;
import java.util.Map;

public class Customer {

	Bank bank = new Bank();
	Map <Integer,String> account = new HashMap<>();
	private int balance;
	
	public Customer() {
		new Customer(0,"홍길동",1001,100000);
		new Customer(0,"김미선",1002,200000);
		new Customer(0,"이순신",1003,100000);
		new Customer(1,"홍길동",2001,500000);
		new Customer(1,"김미선",2002,100000);
		new Customer(1,"짱구",2003,6000);
		
	}public Customer(int bankNum, String cusName, int accNum, int balance) {
		account.put(accNum, cusName);
		bank.bank.get(bankNum);
		this.balance = balance;
	}
	
}
