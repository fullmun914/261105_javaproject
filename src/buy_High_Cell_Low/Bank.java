package buy_High_Cell_Low;

public class Bank {
	private String type;
	private double interest;
	private int insMoney, endQuarter;
	
	public Bank() {
	};
	public Bank(String type, double interest) {
		this.type = type;
		this.interest = interest;
	}
	public String getType() {
		return type;
	}
	public double getInterest() {
		return interest;
		
	}
	public int getInsMoney() {
		return insMoney;
	}
	public void setInsMoney(int insMoney) {
		this.insMoney = insMoney;
	}
	public int getEndQuarter() {
		return endQuarter;
	}
	public void setEndQuarter(int endQuarter) {
		this.endQuarter = endQuarter;
	};
}
