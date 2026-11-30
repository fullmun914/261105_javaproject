package day21;

import java.util.Arrays;
import java.util.List;

public enum Coffee {
//	AMERICANO(2000,Arrays.asList("샷추가","사이즈업")),
//	LATTE(3000,Arrays.asList("우유추가","오트추가","샷추가")),
//	MOCHA(4500,Arrays.asList("초코추가","우유추가","휘핑크림 추가")),
//	CAPUCHINO(5000,Arrays.asList("샷추가","우유추가"));
	AMERICANO(2000),
	LATTE(3000),
	MOCHA(4500),
	CAPUCHINO(5000);
	
	private final int price;
//	private final List<String> option;
	
	Coffee(int price){
		this.price = price;
//		this.option=option;
	}

	public int getPrice() {
		return price;
	}

//	public List<String> getOption() {
//		return option;
//	}
	
}
