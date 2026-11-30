package day20;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StreamEx01{

	public static void main(String[] args) {
//		클래스 생성
		List<Student> list = new ArrayList<>();
		
//		10명의 학생 추가
		list.add(new Student("Kim",80)); 
		list.add(new Student("Hong",25)); 
		list.add(new Student("Lee",45)); 
		list.add(new Student("Park",97)); 
		list.add(new Student("Cha",65)); 
		list.add(new Student("Choi",41)); 
		list.add(new Student("Han",68)); 
		list.add(new Student("Jin",75)); 
		list.add(new Student("Kwak",73)); 
		list.add(new Student("Ha",98)); 
		
//		stream구성해서 출력 forEach
		list.stream().forEach(System.out::println);
		
//		모든 학생들의 점수 합계 sum
		System.out.println("<<<<모든 학생 점수 합계>>>>");
		int sum = list.stream().mapToInt(n->n.getScore()).sum();
		System.out.println(sum+"점");
		
//		모든 학생의 인원수 count
		System.out.println("<<<<모든 학생 인원수>>>>");
		System.out.print(list.stream().count());
		System.out.println("명");
		
//		점수가 80 이상인 학생의 인원수 filter count
		System.out.println("<<<<점수가 80 이상인 학생의 인원수>>>>");
		System.out.print(list.stream().filter(n->n.getScore()>=80).count());
		System.out.println("명");
		
//		이름순 정렬 출력 compareTo . implements Comparator
		System.out.println("<<<<이름순 정렬 출력>>>>"); 
		list.stream().sorted().forEach(System.out::println); // > 1
		
		list.stream().sorted(new Comparator<Student>(){ // > 2

			@Override
			public int compare(Student o1, Student o2) {
				
				return o1.getName().compareTo(o2.getName());
			}
			
		});
		
	}

}
class Student implements Comparable<Student>{
	private String name;
	private int score;
	public Student() {}
	public Student(String name, int score) {
		this.name = name;
		this.score = score;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}
	@Override
	public String toString() {
		return name + " : " + score + "점";
	}
	@Override
	public int compareTo(Student o) {
		return this.getName().compareTo(o.getName());
	}
}
