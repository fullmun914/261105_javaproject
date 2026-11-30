package day21;

import java.io.IOException;

public class File01 {

	public static void main(String[] args) {
		System.out.println("기본 출력 스트림");
//		표준 입력 스트림
//		표준 바이트 단위 스트림
//		아스키 코드 값 넣어야 함
		try {
			int r = System.in.read();
			System.out.println((char)r);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
