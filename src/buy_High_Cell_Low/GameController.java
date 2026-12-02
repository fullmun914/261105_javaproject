package buy_High_Cell_Low;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GameController {

	List<Stock> ctrStock = new ArrayList<>();
	List<Coin> ctrCoin = new ArrayList<>();
	Bank b = new Bank();
	String can="";
	int money = 100000, op, quarter = 1, select, changeMoney, cnt, have, end;
	double[] stockPercent = new double[3], coinPercent = new double[3];

	public void gameStart(Scanner s) throws InterruptedException {
		System.out.println("--------------Game Start--------------");
		firstSet();
		repeat(s);
		do {
			if(quarter>=20||(have==0&&b.getInsMoney()==0&&money==0)) {
				System.out.println("---------Game Over--------");
				break;
			}else if(b.getInsMoney()!=0) {
				do {
					System.out.println("적금이 만료되지 않아 다음분기로 넘어갑니다.");
					nextQuarterSet();
				}while(b.getEndQuarter()!=quarter);
				repeat(s);
			}else {
				nextQuarterSet();
				repeat(s);
			}
		} while (true);
	}

	public int getMoney() {
		return money;
	}

	public void repeat(Scanner s) throws InterruptedException {
		System.out.println("\n    <<<<<<<" + quarter + "분기가 시작됩니다.>>>>>>>\n");
		loading();
		System.out.println();
		prnStockList();
		prnCoinList();
		do {
			if(end==1) {
				System.out.println("적금이 만기가 되었습니다.");
				end=0;
			}
			wallet();
			System.out.println("1. 주식 구매 | 2. 코인 구매 | 3. 주식 매도 | 4. 코인 매도 | 5. 예금 "+can+" | 6. 다음 분기로");
			System.out.print("무엇을 하시겠습니까? > ");
			op = s.nextInt();
			while (!checkRange(op, 1, 6)) {
				System.out.println("존재하지 않는 메뉴입니다. 다시 입력해주세요.");
				op = s.nextInt();
			}
			switch (op) {
			case 1:
				buyStock(s);
				break;
			case 2:
				buyCoin(s);
				break;
			case 3:
				sellStock(s);
				break;
			case 4:
				sellCoin(s);
				break;
			case 5:
				saving(s);
				break;
			case 6:
				System.out.println("다음 분기로 넘어갑니다.");
				break;
			}
		} while (op != 6);

	}

	public void nextQuarterSet() {
		quarter++;
		int changeValue = 0;
		int n = 0;
		for (Stock i : ctrStock) {
			i.ranSitu();
			stockPercent[n] = Math.round(i.getStockPercent()*100)/100.0;
			if (i.getStockValue() != 0) {
				changeValue = (int) (stockPercent[n] * i.getStockValue());
				i.setStockValue(i.getStockValue() + changeValue);
				if(i.ranDel()==true) {
					i.setStockValue(0);
					have-=i.getStockCount();
				}
			}
			n++;
		}
		n=0;
		for (Coin i : ctrCoin) {
			i.ranSitu();
			coinPercent[n] = Math.round(i.getCoinPercent()*100)/100.0;
			if (i.getCoinValue() != 0) {
				changeValue = (int) (coinPercent[n] * i.getCoinValue());
				i.setCoinValue(i.getCoinValue() + changeValue);
				if(i.ranDel()==true) {
					i.setCoinValue(0);
					have-=i.getCoinCount();
				}
			}
			n++;
		}
		changeValue = (int) (b.getInterest() * b.getInsMoney());
		b.setInsMoney(b.getInsMoney() + changeValue);
		if(b.getEndQuarter()==quarter) {
			money+=b.getInsMoney();
			b.setInsMoney(0);
			can="";
			end=1;
		}
	}
	
	private void sellStock(Scanner s) {
		prnStockList();
		System.out.print("몇번 주식을 판매하시겠습니까? > ");
		select = s.nextInt();
		while (!checkRange(select, 1, 3)||ctrStock.get(select-1).getStockValue()==0) {
			System.out.print("판매할 수 없습니다. 다시 고르세요. > ");
			select = s.nextInt();
		}

		System.out.print("몇 주를 판매하시겠습니까? > ");
		cnt = s.nextInt();
		if(cnt<=0) {
			System.out.println("잘못 입력하셨습니다. 판매를 종료합니다.");
		}else if (ctrStock.get(select-1).getStockCount()<cnt) {
			System.out.println("보유 주식보다 많습니다. 판매를 종료합니다.");
		} else {
			System.out.println("판매를 완료하였습니다.");
			money += (ctrStock.get(select - 1).getStockValue() * cnt);
			ctrStock.get(select - 1).setStockCount(-cnt);
			have-=cnt;
		}
	}
	
	private void sellCoin(Scanner s) {
		prnCoinList();
		System.out.print("몇번 코인을 판매하시겠습니까? > ");
		select = s.nextInt();
		while (!checkRange(select, 1, 3)||ctrCoin.get(select-1).getCoinValue()==0) {
			System.out.print("판매할 수 없습니다. 다시 고르세요. > ");
			select = s.nextInt();
		}

		System.out.print("몇 코인을 판매하시겠습니까? > ");
		cnt = s.nextInt();
		if(cnt<=0) {
			System.out.println("잘못 입력하셨습니다. 판매를 종료합니다.");
		}else if (ctrCoin.get(select-1).getCoinCount()<cnt) {
			System.out.println("보유 코인보다 많습니다. 판매를 종료합니다.");
		} else {
			System.out.println("판매를 완료하였습니다.");
			money += (ctrCoin.get(select - 1).getCoinValue() * cnt);
			ctrCoin.get(select - 1).setCoinCount(-cnt);
			have-=cnt;
		}
	}

	public void buyStock(Scanner s) {
		prnStockList();
		System.out.print("몇번 주식을 구매하시겠습니까? > ");
		select = s.nextInt();
		while (!checkRange(select, 1, 3)||ctrStock.get(select-1).getStockValue()==0) {
			System.out.print("구매할 수 없습니다. 다시 고르세요. > ");
			select = s.nextInt();
		}

		System.out.print("몇 주를 구매하시겠습니까? > ");
		cnt = s.nextInt();
		changeMoney = ctrStock.get(select - 1).getStockValue() * cnt;
		if(cnt<=0) {
			System.out.println("잘못 입력하셨습니다. 구매를 취소합니다.");
		}else if (money < changeMoney) {
			System.out.println("보유 현금이 부족합니다. 구매를 취소합니다.");
		} else {
			System.out.println("구매를 완료하였습니다.");
			money -= changeMoney;
			ctrStock.get(select - 1).setStockCount(cnt);
			have+=cnt;
		}
	}

	public void buyCoin(Scanner s) {
		prnCoinList();
		System.out.print("몇번 코인을 구매하시겠습니까? > ");
		select = s.nextInt();
		while (!checkRange(select, 1, 3)||ctrCoin.get(select-1).getCoinValue()==0) {
			System.out.print("구매할 수 없습니다. 다시 고르세요. > ");
			select = s.nextInt();
		}

		System.out.print("몇 개를 구매하시겠습니까? > ");
		cnt = s.nextInt();
		changeMoney = ctrCoin.get(select - 1).getCoinValue() * cnt;
		if(cnt<=0) {
			System.out.println("잘못 입력하셨습니다. 구매를 취소합니다.");
		}else if (money < changeMoney) {
			System.out.println("보유 현금이 부족합니다. 구매를 취소합니다.");
		} else {
			System.out.println("구매를 완료하였습니다.");
			money -= changeMoney;
			ctrCoin.get(select - 1).setCoinCount(cnt);
			have+=cnt;
		}
	}

	public void saving(Scanner s) {
		if(b.getEndQuarter()!=0&&b.getEndQuarter()>quarter) {
			System.out.println("적금이 만기가 되지 않았습니다.");
			can="X";
			return;
		}
		if(quarter>=18) {
			System.out.println("적금이 불가능합니다");
			can="X";
			return;
		}
		System.out.println("얼마를 입금하시겠습니까? > ");
		changeMoney = s.nextInt();
		if(changeMoney<=0) {
			System.out.println("잘못 입력하셨습니다. 적금을 취소합니다.");
		}else if (money < changeMoney) {
			System.out.println("보유 현금이 부족합니다. 적금을 취소합니다.");
		} else {
			System.out.println("적금을 완료하였습니다.");
			money -= changeMoney;
			b.setInsMoney(changeMoney);
			b.setEndQuarter(3 + quarter);
		}
	}

	public void firstSet() {
		ctrStock.add(new Stock("별넷전자", 8, 3, 10000));
		ctrStock.add(new Stock("나플렉스", 16, 5, 5000));
		ctrStock.add(new Stock("타 사 라", 16, 10, 1000));
//		ctrStock.add(new Stock("너희금융",11,5));		
		ctrCoin.add(new Coin("기가코인", 10, 3, 10000));
		ctrCoin.add(new Coin("또치코인", 14, 12, 5000));
		ctrCoin.add(new Coin("솔   라", 22, 9, 3000));
//		ctrCoin.add(new Stock("너희금융",26,20));

//		new Bank("입출금통장",0.02);
		b = new Bank("정기예금", 0.04);
//		new Bank("장기적금",0.06);
	}

	public void prnStockList() {
		int index = 1;
		System.out.println("<<주식>>");
		for (Stock i : ctrStock) {
			if (i.getStockValue() != 0) {
				System.out.println(index + ". " + i.getStockName() + "\t한 주당 가격 : " + i.getStockValue() + "원");
				if(quarter!=1)System.out.println("\t>> 변화 : "+stockPercent[index-1]);
			} else {
				System.out.println(index + ". " + i.getStockName() + "는 상장 폐지되었습니다.");
			}
			index++;
		}
		System.out.println();
	}

	public void prnCoinList() {
		int index = 1;
		System.out.println("<<코인>>");
		for (Coin i : ctrCoin) {
			if (i.getCoinValue() != 0) {
				System.out.println(index + ". " + i.getCoinName() + "\t한 개당 가격 : " + i.getCoinValue() + "원");
				if(quarter!=1)System.out.println("\t>> 변화 : "+coinPercent[index-1]);
			} else {
				System.out.println(index + ". " + i.getCoinName() + "는 상장 폐지되었습니다.");
			}
			index++;
		}
		System.out.println();
	}

	public void wallet() {
		System.out.println("보유 현금 : " + money + "원");
		for (Stock i : ctrStock) {
			if (i.getStockValue() != 0) {
				System.out.print(i.getStockName() + " " + i.getStockCount() + "주 | ");
			}
		}
		for (Coin i : ctrCoin) {
			if (i.getCoinValue() != 0) {
				System.out.print(i.getCoinName() + " " + i.getCoinCount() + "개 | ");
			}
		}
		System.out.println(b.getType() + " " + b.getInsMoney() + "원\n");
	}

	public void loading() throws InterruptedException {
		System.out.println("주식 차트를 불러옵니다.");
		System.out.print("L");
		Thread.sleep(200);
		System.out.print("O");
		Thread.sleep(200);
		System.out.print("A");
		Thread.sleep(200);
		System.out.print("D");
		Thread.sleep(200);
		System.out.print("I");
		Thread.sleep(200);
		System.out.print("N");
		Thread.sleep(200);
		System.out.print("G");
		Thread.sleep(200);
		System.out.print(".");
		Thread.sleep(200);
		System.out.print(".");
		Thread.sleep(200);
		System.out.print(".");
		Thread.sleep(1000);
		System.out.println();
	}

	public boolean checkRange(int insert, int start, int end) {
		if (insert >= start && insert <= end) {
			return true;
		} else
			return false;
	}
}
