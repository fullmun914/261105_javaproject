package day20;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

import wordPackage.Word;

public class Exam01 {

	public static void main(String[] args) {
//		여행비용 구하기
//		여행비용 -> 15세 이상 100(만원) / 15세 미만 80(만원)
//		5명 가족이 패키지 여행 떠난다 가정
//		1. 총여행비용 계산 -> 출력
//		2. 고객명단(이름, 나이, 금액) -> 이름순 정렬 후 출력
//		3. 20살 이상 성인 나이순 정렬 후 출력	
		List<Customer> list = new ArrayList<>();
		list.add(new Customer("코난",7));
		list.add(new Customer("유미란",17));
		list.add(new Customer("유명한",38));
		list.add(new Customer("노애리",37));
		list.add(new Customer("고희도",17));
		
		System.out.print("여행 총 비용 : ");
		System.out.print(list.stream().mapToInt(n->n.getAge()>=15?100:80).sum());
		System.out.println("만원");

		System.out.println("------고객 명단(이름순)------");		
		list.stream().forEach(n->{
				if(n.getAge()>=15) {
					n.setCost(100);}
					else { n.setCost(80);}});
		list.stream().sorted(new Comparator<Customer>() {
			@Override
			public int compare(Customer o1, Customer o2) {
				return o1.getName().compareTo(o2.getName());
			}
			
		}).forEach(System.out::println);
		System.out.println("------20살 이상 성인(나이순)------");
		
		list.stream().sorted(new Comparator<Customer>() {

			@Override
			public int compare(Customer o1, Customer o2) {
				return o1.getAge()-o2.getAge();
			}
			
		}).forEach(System.out::println);;
		
		
		
	}

}
class Customer implements Comparable<Customer>{
	private String name;
	private int age, cost;
	
	public Customer() {}
	public Customer(String name, int age) {
		this.name = name;
		this.age = age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getCost() {
		return cost;
	}
	public void setCost(int cost) {
		this.cost = cost;
	}
	@Override
	public String toString() {
		return "이름 : " + name + "\t나이 : " + age + "세\t비용 : " + cost+"만원";
	}
	@Override
	public int compareTo(Customer o) {
		return 0;
	}
	
}