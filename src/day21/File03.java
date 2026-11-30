package day21;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class File03 {

	public static void main(String[] args) {
//		파일열기
//		보조스트림 사용 -> BufferedReader(FileReader)
//		더이상 리턴 X -> 그만쌓기
		try {
			BufferedReader br = new BufferedReader(new FileReader("test.txt"));
			while(true) {
				String line = br.readLine();
				if(line == null) {
					break;
				}
				System.out.println(line);
			}
			br.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
