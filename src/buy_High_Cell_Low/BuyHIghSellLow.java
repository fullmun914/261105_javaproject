package buy_High_Cell_Low;

import java.io.IOException;
import java.util.Scanner;

public class BuyHIghSellLow {

	public static void main(String[] args) throws IOException, InterruptedException {
		Scanner s = new Scanner(System.in);
		MainController c = new MainController();
		GameController g = new GameController();
		String id = "";
//		test용
//		g.gameStart(s);
//		c.rank();
//		---------------------------
		int mainOp = 0, gameOp;
		do {
			c.locoPrn();
			System.out.println("1. 로그인 | 2. 회원가입 | 3. 종료");
			System.out.print("\n어떤 메뉴를 실행하시겠습니까? > ");
			mainOp = s.nextInt();
			switch (mainOp) {
			case 1:
				id = c.login(s);
				while(id!=null) {
					System.out.println("<<<<<<"+id+"님 환영합니다!>>>>>>\n");
					System.out.println("1. 게임시작 | 2. 게임방법 및 주의사항 | 3. 랭크보기 | 4. 로그아웃");
					System.out.print("\n어떤 메뉴를 실행하시겠습니까? > ");
					gameOp=s.nextInt();
					switch(gameOp) {
					case 1:
						g.gameStart(s);
						c.writeRank(id, g.getMoney());
						break;
					case 2:
						c.rule();
						break;
					case 3 : 
						c.rank();
						break;
					case 4:
						System.out.println("로그아웃 하셨습니다.");
						id=null;
						break;
					default:
						break;
					}
				}
				break;
			case 2:
				c.join(s);
				break;
			case 3:
				System.out.println("게임을 종료합니다. 즐겨주셔서 감사합니다!");
				break;
			default:
				System.out.println("존재하지 않는 메뉴입니다. 다시 눌러주세요.");
				break;
			}
		} while (mainOp != 4);

		s.close();
	}

}
