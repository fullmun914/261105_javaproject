package day21;

import java.util.ArrayList;
import java.util.List;


public class EnumCoffeeMain {

	public static void main(String[] args) {
//		enum클래스 완성
//		주문 클래스 커피에 대한 메뉴, 수량, 가격 출력
//		order클래스 추가 -> 커피랑 수량만 입력하여 가격을 리턴하는
		
		List<Order> order = new ArrayList<>();
//		메뉴추가 -> 출력
//		총금액 출력(stream 사용)
		order.add(new Order(Coffee.AMERICANO,3));
		order.add(new Order(Coffee.CAPUCHINO,1));
		order.add(new Order(Coffee.LATTE,5));
		order.add(new Order(Coffee.MOCHA,2));
		order.stream().forEach(System.out::println);
		int total = order.stream().mapToInt(n->n.getTotal()).sum();
		System.out.println("총 금액 : "+total+"원");
		
		
		
		
	}

}
class Order{
	private Coffee coffee;
	private int count;
	private int total;
	
	public Order(Coffee coffee, int count) {
		this.coffee =coffee;
		this.count = count;
		this.total = coffee.getPrice()*this.count;
	}

	public Coffee getCoffee() {
		return coffee;
	}

	public void setCoffee(Coffee coffee) {
		this.coffee = coffee;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}

	@Override
	public String toString() {
		return coffee + "    \t" + count + "개\t 개당 " + coffee.getPrice() + "원, 총 "+ total+"원";
	}
}