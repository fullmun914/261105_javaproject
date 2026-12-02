package bankPackage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Customer {
	List<Customer> c = new ArrayList<>();
	Bank bank = new Bank();
	private String name, bankName;
	private int balance, accNum, bankNum;

	public Customer() throws IOException {
		c.add(new Customer(1000, "홍길동", 100000, 1001));
//		fileWriter(1000, "홍길동", "입금", 100000);
		c.add(new Customer(1000, "김미선", 200000, 1002));
//		fileWriter(1000, "김미선", "입금", 200000);
		c.add(new Customer(1000, "이순신", 100000, 1003));
//		fileWriter(1000, "이순신", "입금", 100000);
		c.add(new Customer(2000, "홍길동", 500000, 2001));
//		fileWriter(2000, "홍길동", "입금", 500000);
		c.add(new Customer(2000, "김미선", 100000, 2002));
//		fileWriter(2000, "김미선", "입금", 100000);
		c.add(new Customer(2000, "짱구", 6000, 2003));
//		fileWriter(2000, "짱구", "입금", 6000);
	}

	public Customer(int bankNum, String name, int balance, int accNum) throws IOException {
		this.bankName = bank.getBank().get(bankNum);
		this.bankNum = bankNum;
		this.name = name;
		this.balance = balance;
		this.accNum = accNum;
//		loadFromFile -> 기존 통장 파일이 있으면 값을 설정
	}

	public int sameBank(int bankNum) {
		int index = 0;
		for (Customer i : c) {
			if (i.bankNum == bankNum * 1000) {
				index++;
			}
		}
		return index;
	}

	public void fileWriter(int bankNum, String name, String situation, int change) throws IOException {
		int addBalance = 0, addAccNum = 0;
		for (Customer i : c) {
			boolean ok = i.getBankNum() == bankNum && i.getName().equals(name);
			if (ok) {
				addBalance = i.getBalance();
				addAccNum = i.getAccNum();
			}
		}
		File file = new File("(" + addAccNum + ")" + name + "님의 계좌.txt");
		BufferedWriter bw = new BufferedWriter(new FileWriter(file, true));
		String insData = situation + " " + change + "원, 총 " + addBalance + "원\n";
		bw.write(insData);
		bw.close();
	}

	public void prnAccount(int bankNum, Scanner s) throws IOException {
		prnSameBank(bankNum);
		int index = 0;
		System.out.print("읽을 계좌의 계좌번호 : ");
		int scanAccNum = s.nextInt();
		String name = "";
		for (Customer i : c) {
			if (i.getAccNum() == scanAccNum) {
				index++;
				name = i.getName();
			}
		}
		if (index == 0) {
			System.out.println("없는 계좌입니다.");
			return;
		}
		int addAccNum = 0;
		for (Customer i : c) {
			if (bankNum * 1000 == i.getBankNum()) {
				addAccNum = i.getAccNum();
			}
		}
		BufferedReader br = new BufferedReader(new FileReader("(" + addAccNum + ")" + name + "님의 계좌.txt"));
		for (Customer i : c) {
			boolean ok = i.getBankNum() == bankNum * 1000 && i.getName().equals(name);
			if (ok) {
//				String line = "";
//				String lastline="";
//				while((line = br.readLine())!=null) {
//					lastline=line;
//				}
//				if(lastline!=null&&lastline.contains("원, 총 ")) {
//					String[] parts = lastline.split("원, 총 ");
//					balance= Integer.parseInt(parts[1);
//				}
				while (true) {
					String line = br.readLine();
					if (line == null) {
						break;
					}
					System.out.println(line);
				}
			}
		}
		br.close();
	}
	
	public void loadFromFile(int addAccNum, String name) throws IOException {
		File searchFile = new File("(" + addAccNum + ")" + name + "님의 계좌.txt");
		BufferedReader br = new BufferedReader(new FileReader(searchFile));
		String lastLine="",line="";
		while(true) {
			line = br.readLine();
			if(line!=null) {
				lastLine = line;
			}else {
				break;
			}
		}
//		situation + " " + change + "원, 총 " + addBalance + "원\n"
		String read[] = lastLine.split("원, 총 ");
//		read[0].substring(read[0].indexOf(" ")+1);
		this.setBalance(Integer.parseInt(read[1].substring(0, read[1].indexOf("원"))));
		br.close();
	}

	public void addAccount(int bankNum, Scanner s, int perNum) throws IOException {
		System.out.print("계좌 주인 명 : ");
		String name = s.next();
		System.out.print("최초 입금액 : ");
		int balance = s.nextInt();
		int setAccNum = (bankNum * 1000) + perNum + 1;
		c.add(new Customer(bankNum * 1000, name, balance, setAccNum));
		prnSameBank(bankNum);
		System.out.println(name + "님의 계좌가 생성되었습니다.");
		fileWriter(bankNum * 1000, name, "입금", balance);
	}

	public void deposit(int bankNum, Scanner s) throws IOException {
		prnSameBank(bankNum);
		int index = 0;
		System.out.print("입금할 계좌번호 : ");
		int dAccNum = s.nextInt();
		String name = "";
		for (Customer i : c) {
			if (i.getAccNum() == dAccNum) {
				index++;
				name = i.getName();
			}
		}
		if (index == 0) {
			System.out.println("없는 계좌입니다.");
			return;
		}
		System.out.print("얼마 입금하시겠습니까 : ");
		int deposit = s.nextInt();
		for (Customer i : c) {
			boolean ok = i.getBankNum() == bankNum * 1000 && i.getName().equals(name);
			if (ok) {
				i.setBalance(i.getBalance() + deposit);
			}
		}
		System.out.println(name + "님 계좌에 " + deposit + "원이 입금되었습니다.");
		fileWriter(bankNum * 1000, name, "입금", deposit);
	}

	public void withdrawal(int bankNum, Scanner s) throws IOException {
		prnSameBank(bankNum);
		int index = 0;
		System.out.print("출금할 계좌번호 : ");
		int wAccNum = s.nextInt();
		String name = "";
		for (Customer i : c) {
			if (i.getAccNum() == wAccNum) {
				index++;
				name = i.getName();
			}
		}
		if (index == 0) {
			System.out.println("없는 계좌입니다.");
			return;
		}
		System.out.print("얼마 출금하시겠습니까 : ");
		int withdrawal = s.nextInt();
		for (Customer i : c) {
			if (i.getBalance() < withdrawal) {
				System.out.println("한도를 초과했습니다.");
				return;
			}
			boolean ok = i.getBankNum() == bankNum * 1000 && i.getName().equals(name);
			if (ok) {
				i.setBalance(i.getBalance() - withdrawal);
			}
		}
		System.out.println(name + "님 계좌에 " + withdrawal + "원이 출금되었습니다.");
		fileWriter(bankNum * 1000, name, "출금", withdrawal);
	}

	public void remittance(int bankNum, Scanner s) throws IOException {
		prnAll(bankNum);
		System.out.print("출금할 계좌 계좌번호 : ");
		int wAccNum = s.nextInt();
		boolean ok = (wAccNum / 1000) == bankNum;
		if (!ok) {
			System.out.println("출금은 해당 은행에서만 가능합니다.");
			return;
		}
		String wAccName = "";
		int index = 0;
		System.out.print("입금할 계좌 계좌번호 : ");
		int dAccNum = s.nextInt();
		for (Customer i : c) {
			if (i.getAccNum() == dAccNum) {
				index++;
				name = i.getName();
			}
		}
		if (index == 0) {
			System.out.println("없는 계좌입니다.");
			return;
		}
		System.out.print("출금액 : ");
		int remittance = s.nextInt();
		String dAccName = "";
		for (Customer i : c) {
			if (i.getBalance() < remittance && wAccNum == i.getAccNum()) {
				System.out.println("한도를 초과했습니다.");
				return ;
			}else {
			if (wAccNum == i.getAccNum()) {
				i.setBalance(i.getBalance() - remittance);
				wAccName = i.getName();
				System.out.println(wAccName + "님 계좌에 " + remittance + "원이 출금되었습니다.");
				fileWriter(bankNum * 1000, wAccName, "출금", remittance);
			}
			if (dAccNum == i.getAccNum()) {
				i.setBalance(i.getBalance() + remittance);
				dAccName = i.getName();
				System.out.println(dAccName + "님 계좌에 " + remittance + "원이 입금되었습니다.");
				fileWriter(bankNum * 1000, dAccName, "입금", remittance);
			}
			}
		}
	}

	public void prnSameBank(int bankNum) {
		for (Customer i : c) {
			if (i.getBankNum() == bankNum * 1000) {
				System.out.println("계좌번호 : " + i.getAccNum() + ", 계좌주 : " + i.getName());
			}
		}
	}

	public void prnAll(int bankNum) {
		for (Customer i : c) {
			System.out.println("계좌번호 : " + i.getAccNum() + ", 계좌주 : " + i.getName() + ", 총액 : " + i.getBalance() + "원");
		}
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
