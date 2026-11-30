package bankPackage;

import java.util.Scanner;

public class BankMain {

	public static void main(String[] args) {
		Customer c = new Customer();
		Scanner s = new Scanner(System.in);
		int doBank = -1, bankEnter = -1, workAccount = -1;
		do {
			System.out.print("1.은행 방문\t2.은행 추가\t3.종료 : ");
			doBank = s.nextInt();
			if (doBank == 1) {
				System.out.print("어떤 은행을 방문하시겠습니까? : ");
				c.bank.prnBank();
				bankEnter = s.nextInt();
				while (bankEnter >= c.bank.bank.size() || bankEnter <= 0) {
					System.out.println("없는 은행입니다. 다시 입력하세요.");
					bankEnter = s.nextInt();
				}
				do {
					System.out.println("1.계좌 생성\t2.입금\t3.출금\n4.송금\t5.통장출력\t6.뒤로가기");
					System.out.print("어떤 업무를 보시겠습니까? : ");
					workAccount = s.nextInt();
					switch (workAccount) {
					case 1:
						c.addAccount(bankEnter,s);
						break;
					case 2:
						c.deposit(bankEnter,s);
						break;
					case 3:
						c.withdrawal();
						break;
					case 4:
						c.remittance();
						break;
					case 5:
						c.prnAccount();
						break;
					case 6:
						System.out.println("뒤로가기");
						break;
					default:
						System.out.println("잘못 입력하셨습니다. 다시 입력하세요.");
						break;
					}
				} while (workAccount != 6);
			} else if (doBank == 2) {
				System.out.print("추기할 은행 이름(은행 빼고 이름만 써주세요) : ");
				String addBank = s.next() + "은행";
				c.bank.addBank(addBank);
			} else if (doBank == 3) {
				System.out.println("은행업무 종료");
				break;
			} else {
				System.out.println("없는 번호입니다. 다시 선택하세요");
			}
			bankEnter = s.nextInt();

		} while (doBank != 3);
	}

}
