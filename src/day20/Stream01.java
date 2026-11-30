package day20;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Stream01 {

	public static void main(String[] args) {
		int arr[] = new int[15];
		for (int i = 0; i < 15; i++) {
			arr[i] = ((int) (Math.random() * 10) + 1);
		}
		System.out.println(Arrays.toString(arr));
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];
		}
		System.out.println(sum);

		System.out.println("Stream 구성방식");
		int s = Arrays.stream(arr).sum();
		System.out.println(s);

		IntStream in = Arrays.stream(arr);
		long count = in.count();
		System.out.println(count);

//		이미 소모되어 사용불가
//		int s1 = in.sum();
//		System.out.println(s1);

		OptionalDouble od = Arrays.stream(arr).average();// Optional -> null방지
		System.out.println(od.getAsDouble());

//		filter 5 이상인 값만 합계
		int s2 = Arrays.stream(arr).filter(n -> n >= 5).sum();
		System.out.println(s2);

//		5이상 값만 리스트로 변환
//		intStream을 이용하여 조건에 맞는 값만 추출 -> list<Integer> 리턴 (.boxed())
		List<Integer> list = 
				Arrays.stream(arr).filter(n -> n >= 5).boxed()
				.collect(Collectors.toList());
		System.out.println(list);
		
		int[] arrInt = Arrays.stream(arr).filter(n-> n>=5).distinct().sorted().toArray();
		System.out.println(Arrays.toString(arrInt));
		
//		anyMatch
		boolean any = Arrays.stream(arr).anyMatch(n->n==7);
		System.out.println(any);
		
		OptionalInt findFirst = Arrays.stream(arr).filter(n->n>5).findFirst();
		System.out.println(findFirst.getAsInt());
		
	}

}
