package day20;

import java.util.Arrays;

public class Stream03 {
	public static void main(String[] args) {
		
		int arr[] = {5,7,4,8,9,6,5,2,1,4,5,6,3,8,7,9};
//		스트림으로 구성하여 중복제거, 정렬, 짝수출력
//		스트림으로 구성하여 중복제거, 정렬, 홀수만 배열로
		Arrays.stream(arr).distinct().sorted().filter(n->n%2==0).forEach(n->System.out.print(n+" "));
		System.out.println();
		System.out.println("----------------------------");
		int arrOdd[] = Arrays.stream(arr).distinct().sorted().filter((n->n%2==1)).toArray();
		System.out.println(Arrays.toString(arrOdd));
		
	}
}
