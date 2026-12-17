package day22;

import java.util.ArrayList;
import java.util.List;

public class Random {

	public static void main(String[] args) {
		List<Integer> a = new ArrayList<>();
		List<Integer> b = new ArrayList<>();
		List<Integer> c = new ArrayList<>();
		List<Integer> d = new ArrayList<>();
		for(int i=0; i<28;i++) {
			a.add((int)(Math.random()*21)+20);
		}
		for(int i=0; i<28;i++) {
			b.add((int)(Math.random()*31)+10);
		}
		for(int i=0; i<28;i++) {
			c.add((int)(Math.random()*11));
		}
		for(int i=0; i<28;i++) {
			d.add((int)(Math.random()*11));
		}
		int num=0;
		for(int i=0; i<28;i++) {
			System.out.print(a.get(i)+"/");
			System.out.print(b.get(i)+"/");
			System.out.print(c.get(i)+"/");
			System.out.print(d.get(i)+"/");
			num=a.get(i)+b.get(i)+c.get(i)+d.get(i);
			if(num>=90) {
				System.out.println('A');
			}else if(num>=80) {
				System.out.println('B');
			}else if(num>=70) {
				System.out.println('C');
			}else if(num>=60) {
				System.out.println('D');
			}else {
				System.out.println('F');
			}
		}
		
		
		
	}

}
