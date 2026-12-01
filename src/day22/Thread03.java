package day22;

public class Thread03 {

	public static void main(String[] args) {
//		1~50 출력 후 합/ 1초 후 / 51~100 출력 후 합 / 1초 후 / 두개 합 출력(main)
		
//		메인 실행 시간
		System.out.println("main 실행 -> "+System.currentTimeMillis());
		
		JoinTest t = new JoinTest(1,50);
		JoinTest t2 = new JoinTest(51,100);
		
		t.start();
		try {
			t.join();
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Thread 1 > total : "+t.getTotal());
		
		t2.start();
		try {
			t.join();
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Thread 2 > total : "+t2.getTotal());
		
		System.out.println("last Total : "+(t.getTotal()+t2.getTotal()));
		
		System.out.println("main end -> "+System.currentTimeMillis());
	}

}
class JoinTest extends Thread{
	private int start, end, total;
	public JoinTest(int start, int end) {
		this.start = start;
		this.end = end;
	}

	@Override
	public void run() {
		for(int i=start;i<=end;i++) {
			System.out.println(i+". Thread Name -> "+getName());
			total+=i;
		}
	}

	public int getStart() {
		return start;
	}

	public void setStart(int start) {
		this.start = start;
	}

	public int getEnd() {
		return end;
	}

	public void setEnd(int end) {
		this.end = end;
	}

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}

	@Override
	public String toString() {
		return "JoinTest [start=" + start + ", end=" + end + ", total=" + total + "]";
	}
	
	
	
}