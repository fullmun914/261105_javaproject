package day22;

public class Thread01 {

	public static void main(String[] args) {
//		Thread -> 실제 작업을 수행하는 단위
//		프로그램이 실행되면 OS로부터 메모리를 할당받아 process의 상태가 됨
//		process 안에 작은 작업단위인 Thread단위로 실제 작업 수행
//		Thread는 실제 CPU가 작업을 처리하는 단위
//		multi-thread : 여러개의 스레드가 동시에 수행되는 프로그램
//		CPU는 시간을 짧게 쪼개서 Thread를 번갈아 수행(시분할 처리)
//		사용자 입장에서는 동시에 처리되는 듯한 효과를 가지게 됨
//		스레드는 각자 자신의 작업영역을 가짐 -> context
//		공유된 자원 (자바 -> static) 이 있음
//		여러 스레드가 그 공유된 자원을 서로 사용하ㅕ고 경쟁 발생
//		그 경쟁 구역을 임계영역(critical section)
//		임계영역에서 공유자원 경쟁의 충돌 -> 교착상태(deadlock) 이 발생하지 않도록 잘 처리
//		없애기 위해 -> 동기화(순차처리)를 구현하여 충돌 막을 수 있음
//		스레드의 상태변환
//		생성(new) -> 준비(runnable) -> 실행(running) ->
//		대기(waiting/blocked) -> 실행  --> 이 구간 반복하다 종료(terminated)
		
//		thread 구한 방법 3가니
//		1. Thread class 상속
//		2. runnable 인터페이스 구현하여 만들기
//		자바가 다중상속을 허용하지 않아서..
//		만약 클래스가 다른 클래스를 상속중이라면 -> 인터페이스를 구현해 사용
		
//		메인 스레드의 이름 가져오기
		System.out.println("Main클래스"+Thread.currentThread().getName());
		MyThread th = new MyThread();
//		쓰레드에서는 run 메서드를 실행할때는 start라는걸 호출해야 실행가능
//		th.run() XX th.start() OO
		th.start();
		
		MyThread th2 = new MyThread();
		th2.start();
		
//		두 스레드가 왔다갔다하며 출력(중간중간 바뀜)
//		main은 짧아서 클래스 이름과 종료를 가장 먼저 처리하고 스레드 두개가 시작
		System.out.println("Main 종료");
	}

}

class MyThread extends Thread{

//	source -> override에서 run 가져오기
	@Override
	public void run() {
//		1~20000까지 반복출력
//		getName() : 상속받은 쓰레드 이름
		for(int i=1;i<=2000;i++) {
			System.out.println(i+". thread > "+getName());
		}
	}
//	run 메서드 구현해서 사용
	
	
}