package buy_High_Cell_Low;

public class Stock {
	private String stockName; //종목이름
	//유저가 가질 갯수, 랜덤 변화정도, 랜덤 변화 시작값, 
	private int stockCount, stockRanRange, stockRanStart, stockValue;
	private double stockPercent; //최종 변화값
	private boolean stockSitu, stockDel; //상승하락, 회사 부도
	
	public Stock() {
	}
	public Stock(String name, int range, int start,int value) {
		this.stockName = name;
		this.stockRanRange = range;
		this.stockRanStart = start;
		this.stockValue = value;
	}
	public boolean ranSitu() {
		int yOrn = (int)Math.random()*2;
		if(yOrn==0) {
			stockSitu=false;
		}else {
			stockSitu=true;
		}
		return stockSitu;
	}
	public int getStockCount() {
		return stockCount;
	}
	public void setStockCount(int stockCount) {
		this.stockCount = stockCount;
	}
	public boolean isStockSitu() {
		int yOrn = (int)Math.random()*2;
		if(yOrn==0) {
			stockSitu=false;
		}else {
			stockSitu=true;
		}
		return stockSitu;
	}
	public void setStockSitu(boolean stockSitu) {
		this.stockSitu = stockSitu;
	}
	public String getStockName() {
		return stockName;
	}
	public int getStockRanRange() {
		return stockRanRange;
	}
	public int getStockRanStart() {
		return stockRanStart;
	}
	public double getStockPercent() {
		double ran = (double)((Math.random()*this.stockRanRange)+this.stockRanStart)/100;
		if(!stockSitu) {
			ran*=-1;
		}
		return ran;
	}
	public void setStockValue(int stockValue) {
		this.stockPercent = stockValue;
	}
	public boolean isStockDel() {
		int ran = (int)(Math.random()*100)+1;
		if(ran>95) {
			stockDel=true;
		}
		return stockDel;
	}
	public void setStockDel(boolean stockDel) {
		this.stockDel = stockDel;
	}
	public int getStockValue() {
		return stockValue;
	}
	
}
