package day20;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class Lamda01 {

	public static void main(String[] args) {
		String email = "abcd@naver.com";
		String result = email.substring(0,5).concat("1111");
		System.out.println(result);
		
		List<Integer> list = new ArrayList<>();
		for(int i=0;i<5;i++) {
			list.add((int)(Math.random()*10)+1);
		}
		for(int i:list) {
			System.out.print(i+" ");
		}
		System.out.println();
		
		System.out.println("foreach");
		list.forEach(n->{System.out.print(n + " ");});
		System.out.println();
		
		Consumer<Integer> method01 = (n)->{
			System.out.print(n+" ");
		};
		list.forEach(method01);
		System.out.println();
		
		Map<String, Integer> map = new HashMap<>();
		map.put("Hong", 78);
		map.put("Kim", 98);
		map.put("Lee", 52);
		map.put("Park", 63);
		map.put("Choi", 58);
		
		for(String key : map.keySet()) {
			System.out.print("("+key+":"+map.get(key)+") ");
		}
		System.out.println();
		
		System.out.println("forEach");
		map.forEach((k,v)->{System.out.print("("+k+":"+v+") ");});
		System.out.println();
		
//		함수형 인터페이스 구현
		Number sum = (a,b)->{
			return a+b;
		};
		
		int s = sum.add(100, 200);
		System.out.println(s);
		
	}

}
@FunctionalInterface
interface Number{
	int add(int a,int b);
}
