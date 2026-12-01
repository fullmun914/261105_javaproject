package bankPackage;

import java.io.IOException;
import java.util.Scanner;

public class BankMain {

	public static void main(String[] args) throws IOException {
		Customer c = new Customer();
		Scanner s = new Scanner(System.in);
		int doBank = -1, bankEnter = -1, workAccount = -1;
		do {
			try {
				System.out.print("1.은행 방문\t2.은행 추가\t3.종료 : ");
				doBank = s.nextInt();
				if (doBank == 1) {
					System.out.print("어떤 은행을 방문하시겠습니까? : ");
					c.bank.prnBank();
					bankEnter = s.nextInt();
					while (bankEnter > c.bank.bank.size() || bankEnter <= 0) {
						System.out.println("없는 은행입니다. 다시 입력하세요.");
						bankEnter = s.nextInt();
					}
					do {
						try {
							System.out.println("1.계좌 생성\t2.현금 입금\t3.현금 출금\n4.계좌 송금\t5.통장 출력\t6.뒤로가기");
							System.out.print("어떤 업무를 보시겠습니까? : ");
							workAccount = s.nextInt();
							switch (workAccount) {
							case 1:
								int perNum = c.sameBank(bankEnter);
								c.addAccount(bankEnter, s, perNum);
								break;
							case 2:
								c.deposit(bankEnter, s);
								break;
							case 3:
								c.withdrawal(bankEnter, s);
								break;
							case 4:
								c.remittance(bankEnter, s);
								break;
							case 5:
								c.prnAccount(bankEnter, s);
								break;
							case 6:
								System.out.println("뒤로가기");
								break;
							default:
								System.out.println("잘못 입력하셨습니다. 다시 입력하세요.");
								break;
							}
						} catch (Exception e) {
							e.getMessage();
							e.printStackTrace();
						}
					} while (workAccount != 6);
				} else if (doBank == 2) {
					System.out.print("추기할 은행 이름(은행 빼고 이름만 써주세요) : ");
					String addBank = s.next() + "은행";
					c.bank.addBank(addBank);
					System.out.println(addBank + "이 생성되었습니다.");
					continue;
				} else if (doBank == 3) {
					System.out.println("은행업무 종료");
					break;
				} else {
					System.out.println("없는 번호입니다. 다시 선택하세요");
				}
				bankEnter = s.nextInt();

			} catch (Exception e) {
				e.getMessage();
				e.printStackTrace();
			}
		} while (doBank != 3);

	}

}
