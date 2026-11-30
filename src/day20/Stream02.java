package day20;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Stream02 {

	public static void main(String[] args) {

//		리스트 1~20 랜덤수 10개저장
		List<Integer> list = new ArrayList<>();
		while(list.size()<10) {
			list.add((int)(Math.random()*20)+1);
		}
		System.out.println(list);
		
//		출력
		list.stream().forEach(n->System.out.print(n+" "));
		System.out.println();
//		중복제거, 출력
		list.stream().distinct().forEach(n->System.out.print(n+" "));
		System.out.println();
//		중복제거, 정렬, 출력
		list.stream().distinct().sorted().forEach(n->System.out.print(n+" "));
		
//		메서드 호출 방식
//		:: 클래스명 :: 메서드명 / 객체명 :: 메서드명
//		n->n.toLowerCase() => String :: toLowerCase
		list.stream().forEach(n->System.out.println(n));
		list.stream().forEach(System.out::println);
		
//		int -> 연산가능 / Integer -> 연산 불가능 => sum() avaerage() 불가능
//		int -> Integer => boxed()
//		Integer -> int => map을 이용하여 기본형 스트림으로 수정
//		mapToInt, mapToDouble
		int sum = list.stream().mapToInt(n->n.intValue()).sum();
		System.out.println(sum);
		int sum2 = list.stream().mapToInt(Integer::intValue).sum();
		System.out.println(sum2);
		
//		stream객체 생성
		Stream<Integer> stream01 = Stream.of(10,20,30,40,50);
		int total = stream01.mapToInt(Integer::intValue).sum();// stream01은 소모되어 죽음
		System.out.println(total); 
	}

}
