package day22;

public class Thread02 {

	public static void main(String[] args) {
		System.out.println("main() > "+Thread.currentThread().getName());
		
		MyThread2 th = new MyThread2();
//		인터페이스로 구현한 스레드 객체는 스레드의 실 객체가 없음(start(가 없음)->실행 불가
//		-> 따로 만들어서 넣어주어야 함
		Thread t = new Thread(th);
		t.start();
		
		try {
			t.join();
			Thread.sleep(1000); // 1초 -> 1000
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
//		t 쓰레드 실행결과에 따라 t2값에 반영되어야 하는 경우(t먼저 모두 처리해야 하는 경우)
//		join() -> 쓰레드가 실행을 마칠 때까지 기다리는 대기상태
		
//		sleep() : 일정시간동안 스레드를 중지하고 대기 상태를 만듦
		
		Thread t2 = new Thread(new MyThread2());
		t2.start();
		try {
			t2.join();
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		System.out.println("main end!");
	}

}
class MyThread2 implements Runnable{

	@Override
	public void run() {
//		스레드 getName() 구현 안되어있음
		for(int i=1;i<=2000;i++) {
			System.out.println(i+". Thread > "+Thread.currentThread().getName());
		}
		
	}
	
}