package day21;

//부과세
enum Category{
	FOOD(0.1),
	CLOTHING(0.08),
	ELECTRONICS(0.15);
	
	private final double vatRate;
	
	Category (double vatRate){
		this.vatRate = vatRate;
	}
//	변수저장 생성자
	public double getVatRate() {
		return vatRate;
	}
}

class Product{
	private String name;
	private Category category;
	private int price;
	
	public Product(String name, Category category, int price) {
		this.name=name;
		this.category = category;
		this.price = price;
	}
//	부과세 포함가
	public int getPriveWithVAT() {
		double vat = category.getVatRate() * price;
		return (int)(price+vat);
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Category getCategory() {
		return category;
	}
	public void setCategory(Category category) {
		this.category = category;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "Product [name=" + name + ", category=" + category + ", price=" + price + "]";
	}
}

public class Enum02 {

	public static void main(String[] args) {
		Product p = new Product("호박",Category.FOOD,20000);
		System.out.println(p);
		System.out.println("금액 : "+p.getPriveWithVAT());
		Product p1 = new Product("겨울패딩",Category.CLOTHING,100000);
		System.out.println(p1);
		System.out.println("금액 : "+p1.getPriveWithVAT());
		Product p2 = new Product("맥북",Category.ELECTRONICS,2000000);
		System.out.println(p2);
		System.out.println("금액 : "+p2.getPriveWithVAT());
	}

}
