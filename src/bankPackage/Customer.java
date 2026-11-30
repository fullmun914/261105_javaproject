package bankPackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Customer {
	List<Customer> c = new ArrayList<>();
	Bank bank = new Bank();
	private String name, bankName;
	private int balance, accNum, bankNum;
	static int index;
	
	public Customer() {
		c.add(new Customer(1000,"홍길동",100000));
		c.add(new Customer(1000,"김미선",200000));
		c.add(new Customer(1000,"이순신",100000));
		c.add(new Customer(2000,"홍길동",500000));
		c.add(new Customer(2000,"김미선",100000));
		c.add(new Customer(2000,"짱구",6000));
	}
	public Customer(int bankNum, String name, int balance) {
		this.bankName = bank.getBank().get(bankNum);
		this.bankNum = bankNum;
		this.name = name;
		this.balance = balance;
		index = 0;
		for(Customer i : c) {
			if(i.bankNum==bankNum) {
				index++;
			}
		}
		this.accNum=bankNum+index+1;
	}
	public void addAccount(int bankNum, Scanner s) {
		System.out.print("계좌 주인 명 : ");
		String name = s.next();
		System.out.print("최초 입금액 : ");
		int balance = s.nextInt();
		c.add(new Customer(bankNum*1000,name,balance));
		System.out.println(name+"님의 계좌가 생성되었습니다.");
	}	
	public void deposit(int bankNum, Scanner s) {
		System.out.print("계좌 주인 명 : ");
		String name = s.next();
		System.out.print("얼마 입금하시겠습니까 : ");
		int deposit = s.nextInt();
		for(Customer i : c) {
			boolean ok = i.getBankName().equals(bank.getBank().get(bankNum))&&i.getName().equals(name);
			if(ok) {				
				i.setBalance(this.getBalance()+deposit);
			}
		}
		System.out.println(name+"님 계좌에 "+deposit+"원이 입금되었습니다.");
	}
	public void withdrawal() {
		
	}
	public void remittance() {
		
	}
	public void prnAccount() {
		System.out.println(c);
	}
	public List<Customer> getC() {
		return c;
	}
	public void setC(List<Customer> c) {
		this.c = c;
	}
	public Bank getBank() {
		return bank;
	}
	public void setBank(Bank bank) {
		this.bank = bank;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
	public int getBankNum() {
		return bankNum;
	}
	public void setBankNum(int bankNum) {
		this.bankNum = bankNum;
	}
	public int getAccNum() {
		return accNum;
	}
	public void setAccNum(int accNum) {
		this.accNum = accNum;
	}
	@Override
	public String toString() {
		return "Customer [c=" + c + ", bank=" + bank + ", name=" + name + ", bankName=" + bankName + ", balance="
				+ balance + ", accNum=" + accNum + ", bankNum=" + bankNum + "]";
	}
	
}
