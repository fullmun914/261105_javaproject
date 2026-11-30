package day21;

import java.io.File;

public class File04 {

	public static void main(String[] args) {
		File file = new File("D:\\AWeb_281102_kym\\java_workspace");
		File file2 = new File(file,File.separator+"javaProject\\word.txt");
	
		System.out.println(file2.getName()); //파일명, 확장자
		System.out.println(file2.getPath()); //경로 + 파일명,확장자
		System.out.println(file2.getParent()); //경로
	}

}
