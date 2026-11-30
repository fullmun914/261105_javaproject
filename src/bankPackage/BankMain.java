package bankPackage;

import java.util.Scanner;

public class BankMain {

	public static void main(String[] args) {
		Customer c = new Customer();
		Scanner s = new Scanner(System.in);
		int bankEnter = -1, workAccount=-1;
		while(true) {
			System.out.print("어떤 은행을 방문하시겠습니까? (종료 = 0) : ");
			c.bank.prnBank();
			bankEnter = s.nextInt();
			if(bankEnter==0) {
				System.out.println("은행업무 종료");
				break;
			}
			if(bankEnter>=c.bank.bank.size()) {
				System.out.println("없는 은행입니다. 다시 입력하세요.");
			}
		}
	}

}
