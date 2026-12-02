package buy_High_Cell_Low;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GameController {

	List<Stock> ctrStock = new ArrayList<>();
	List<Coin> ctrCoin = new ArrayList<>();
	Bank b = new Bank();
	int money = 100000, op, quarter = 1, buy, cnt, have;

	public void gameStart(Scanner s) throws InterruptedException {
		do {
			System.out.println("--------------Game Start--------------");
			if (quarter == 1) {
				firstSet();
				repeat(s);
			} else if (quarter > 20) {
				if (money == 0) {
					if (b.getInsMoney() != 0) {
						while (b.getEndQuarter() == quarter) {
							nextQuarterSet();
						}
						repeat(s);
					} else if(have==0){
						System.out.println("---------Gane Over--------");
						break;
					}
				} else {
					nextQuarterSet();
					repeat(s);
				}
			} else {
				System.out.println("---------Gane Over--------");
				break;
			}
		} while (true);

	}

	public void repeat(Scanner s) throws InterruptedException {
		System.out.println("-------" + quarter + "분기가 시작됩니다.--------\n");
		loading();
		prnStockList();
		prnCoinList();
		do {
			wallet();
			System.out.println("1. 주식 구매 | 2. 코인 구매 | 3. 주식 매도 | 4. 코인 매도 | 5. 예금 | 6. 다음 분기로");
			System.out.print("무엇을 하시겠습니까? > ");
			op = s.nextInt();
			while (!checkRange(op, 1, 4)) {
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
				cellStock(s);
				break;
			case 4:
				cellCoin(s);
				break;
			case 5:
				saving(s);
				break;
			case 6:
				quarter += 1;
				System.out.println("다음 분기로 넘어갑니다.");
				break;
			}
		} while (op != 4);

	}

	private void cellCoin(Scanner s) {
		// TODO Auto-generated method stub
		
	}

	private void cellStock(Scanner s) {
		// TODO Auto-generated method stub
		
	}

	public void nextQuarterSet() {
		int changeValue = 0;
		for (Stock i : ctrStock) {
			if (i.getStockValue() != 0) {
				changeValue = (int) (i.getStockPercent() * i.getStockValue());
				i.setStockValue(i.getStockValue() + changeValue);
			}
		}
		for (Coin i : ctrCoin) {
			if (i.getCoinValue() != 0) {
				changeValue = (int) (i.getCoinPercent() * i.getCoinValue());
				i.setCoinValue(i.getCoinValue() + changeValue);
			}
		}
		changeValue = (int) b.getInterest() * b.getInsMoney();
		b.setInsMoney(b.getInsMoney() + changeValue);
	}

	public void buyStock(Scanner s) {
		prnStockList();
		System.out.println("몇번 주식을 구매하시겠습니까?");
		buy = s.nextInt();
		while (!checkRange(buy, 1, 3)) {
			System.out.println("존재하지 않는 주식입니다. 다시 고르세요.");
			buy = s.nextInt();
		}

		System.out.println("몇 주를 구매하시겠습니까?");
		cnt = s.nextInt();
		if (money < (ctrStock.get(buy - 1).getStockValue() * cnt)) {
			System.out.println("보유 현금이 부족합니다. 구매를 취소합니다.");
		} else {
			System.out.println("구매를 완료하였습니다.");
			money -= (ctrStock.get(buy - 1).getStockValue() * cnt);
			ctrStock.get(buy - 1).setStockCount(cnt);
			have+=cnt;
		}
	}

	public void buyCoin(Scanner s) {
		prnCoinList();
		System.out.print("몇번 코인을 구매하시겠습니까? > ");
		buy = s.nextInt();
		while (!checkRange(buy, 1, 3)) {
			System.out.println("존재하지 않는 코인입니다. 다시 고르세요. > ");
			buy = s.nextInt();
		}

		System.out.print("몇 개를 구매하시겠습니까? >");
		cnt = s.nextInt();
		if (money < (ctrCoin.get(buy - 1).getCoinValue() * cnt)) {
			System.out.println("보유 현금이 부족합니다. 구매를 취소합니다.");
		} else {
			System.out.println("구매를 완료하였습니다.");
			money -= (ctrCoin.get(buy - 1).getCoinValue() * cnt);
			ctrCoin.get(buy - 1).setCoinCount(cnt);
			have+=cnt;
		}
	}

	public void saving(Scanner s) {
		System.out.println("얼마를 입금하시겠습니까? > ");
		buy = s.nextInt();
		if (money < buy) {
			System.out.println("보유 현금이 부족합니다. 적금을 취소합니다.");
		} else {
			System.out.println("적금을 완료하였습니다.");
			money -= buy;
			b.setInsMoney(buy);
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
			} else {
				System.out.println(index + ". " + i.getStockName() + "는 상장 폐지되었습니다.");
			}
			index++;
		}
	}

	public void prnCoinList() {
		int index = 1;
		System.out.println("<<코인>>");
		for (Coin i : ctrCoin) {
			if (i.getCoinValue() != 0) {
				System.out.println(index + ". " + i.getCoinName() + "\t한 개당 가격 : " + i.getCoinValue() + "원");
			} else {
				System.out.println(index + ". " + i.getCoinName() + "는 상장 폐지되었습니다.");
			}
			index++;
		}
	}

	public void wallet() {
		System.out.println("\n보유 현금 : " + getMoney() + "원");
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
		Thread.sleep(200);
		System.out.println();
	}

	public boolean checkRange(int insert, int start, int end) {
		if (insert >= start && insert <= end) {
			return true;
		} else
			return false;
	}

	public int getMoney() {
		return money;
	}

	public void setMoney(int money) {
		this.money = money;
	}
}
