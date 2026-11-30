package day21;

import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class File02 {

	public static void main(String[] args) throws IOException {
		FileWriter fw = new FileWriter("./src/day21/test.txt");
		
		StringBuffer sb = new StringBuffer();
		
		sb.append(false);
//		String sbString = sb.toString();
		
		for(int i=1;i<=10;i++) {
			String data = i+". test data!!\n"; //쓸 데이터
			fw.write(data);
			fw.write("추가되는 데이터\n");
		}
		fw.close();
		
//		파일 내부 이전 내용 저장, 뒤에 붙이기
		FileWriter fw2 = new  FileWriter("test.txt",true);
		
//		기존에 있던 파일에 데이터 추가
		for(int i=1;i<=10;i++) {
			String data = i+". test data!!\n"; //쓸 데이터
			fw2.write(data);
		}
		fw2.close();
		
		
//		추가모드 없음
		PrintWriter pw = new PrintWriter("writer.txt");
		for(int i=1;i<=10;i++) {
			String data = i+". test data!!\n"; //쓸 데이터
			pw.write(data);
		}
		pw.close();
		
//		추가모드 가능
		PrintWriter pw2 = new PrintWriter(new FileWriter("writer.txt",true));
		for(int i=1;i<=10;i++) {
			String data = i+". test data!!\n"; //쓸 데이터
			pw2.write(data);
		}
		pw2.close();
		
//		바이트 기반
		FileOutputStream output = new FileOutputStream("output.txt");
		for(int i=1; i<=10;i++) {
			String data = i+"test 바이트 기반 스트림\n";
//			값을 변환해서 보내야함
			output.write(data.getBytes());
		}
		output.close();
	}

}
