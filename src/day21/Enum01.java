package day21;

import java.util.Arrays;

enum Company{
	SK, LG, KT, 알뜰폰
}

public class Enum01 {

	public static void main(String[] args) {
		Enum01 e = new Enum01();
		e.testCompany(Company.SK);
		e.testCompany(Company.KT);
		
		Company[] com = Company.values();
		System.out.println(Arrays.toString(com));
		int i = Company.KT.ordinal();
		System.out.println(i);
		
		Company c1 = Company.SK;
		Company c2 = Company.KT;
		
		System.out.println(c1.compareTo(c2));

	}
	
	public void testCompany(Company company) {
		switch(company) {
		case SK:
			System.out.println("통신사 : "+company+", 혜택 : 1개월 무료 넷플릭스 이용권");
			break;
		case LG:
			System.out.println("통신사 : "+company+", 혜택 : 2개월 무료 넷플릭스 이용권");
			break;
		case KT:
			System.out.println("통신사 : "+company+", 혜택 : 3개월 무료 넷플릭스 이용권");
			break;
		case 알뜰폰:
			System.out.println("통신사 : "+company);
			break;
		}
	}

}
