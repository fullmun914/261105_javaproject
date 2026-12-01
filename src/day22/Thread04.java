package day22;

class Bank{
	private int money = 500000;
//	입금(동기화)
	public synchronized void saveMoney(int money, String name) {
		int m = this.money;
		System.out.println("입금 전 잔액 : "+Thread04.myBank.getMoney());
		try {
			System.out.println(name + "님 > "+money+"원 입금을 시작합니다.");
			System.out.println("입금 종료");
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		this.money = m+money;
		System.out.println("입금 후 잔액 : "+Thread04.myBank.getMoney());
	}
	
//	출금
	public synchronized void minusMoney(int money,String name) {
		int m = this.money;
		System.out.println("출금 전 잔액 : "+Thread04.myBank.getMoney());
		try {
			System.out.println(name+"님 > "+money+"원 출금을 시작합니다.");
			System.out.println("출금 종료");
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		this.money = m-money;
		System.out.println("출금 후 잔액 : "+Thread04.myBank.getMoney());
	}

	public int getMoney() {
		return money;
	}

	public void setMoney(int money) {
		this.money = money;
	}

	@Override
	public String toString() {
		return "Bank [money=" + money + "]";
	}
}

class Hong extends Thread{

//	입금
	@Override
	public void run() {
		Thread04.myBank.saveMoney(10000,"홍길동");
	}
}
class HongWife extends Thread{
//	출금
	@Override
	public void run() {
		Thread04.myBank.minusMoney(100000,"홍길동와이프");
	}
}

public class Thread04 {
	
//	계좌의 공유객체
	public static Bank myBank = new Bank();

	public static void main(String[] args) {
//		공유영역 -> 임게영역(critical section)
//		두 개 이상의 스레드가 동시에 접근할 수 있는 구역
//		동시에 여러개의 스레드가 하나의 값을 가지려고 하면 충돌 발생 -> 교착상태(Deadlock)
//		한 순간에 하나의 스레드만 사용 가능하게 하기위한 방법으로 세마포어 기법(semaphore) 사용 => 키랑 비슷
//		세마포어를 얻은 스레드만 접근 가능 -> 나머지 대기상태 => 동기화(synchronized)키워드 사용
//		동기화가 필요한 메서드 앞에 키워드로 선언
		System.out.println("main() -> ");
		System.out.println("현재 잔액 : "+Thread04.myBank.getMoney());
		
		Hong hong = new Hong();
		HongWife wife = new HongWife();
		
		wife.start();
		hong.start();
		
	}

}
