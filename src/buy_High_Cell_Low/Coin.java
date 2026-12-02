package buy_High_Cell_Low;

public class Coin {
	private String coinName; //종목이름
	//유저가 가질 갯수, 랜덤 변화정도, 랜덤 변화 시작값, 최종 변화값
	private int coinCount, coinRanRange, coinRanStart, coinValue;
	private double coinPercent;
	private boolean coinSitu,coinDel; //상승하락, 상장폐지
	
	public Coin() {		
	}
	public Coin(String name, int range, int start, int value) {
		this.coinName = name;
		this.coinRanRange = range;
		this.coinRanStart = start;
		this.coinValue = value;
	}
	public boolean ranSitu() {
		int yOrn = (int)(Math.random()*2);
		if(yOrn==0) {
			coinSitu=false;
		}else {
			coinSitu=true;
		}
		return coinSitu;
	}
	public boolean ranDel() {
		int yOrn = (int)(Math.random()*100);
		if(yOrn<98) {
			coinDel=false;
		}else {
			coinDel=true;
		}
		return coinDel;
	}
	public int getCoinCount() {
		return coinCount;
	}
	public void setCoinCount(int coinCount) {
		this.coinCount += coinCount;
	}
	public double getCoinPercent() {
		double ran = (double)((Math.random()*this.coinRanRange)+this.coinRanStart)/100;
		if (!coinSitu) {
	        ran *= -1;
	    }
		return ran;
	}
	public void setCoinValue(int coinValue) {
		this.coinValue = coinValue;
	}
	public boolean isCoinSitu() {
		return coinSitu;
	}
	public void setCoinSitu(boolean coinSitu) {
		this.coinSitu = coinSitu;
	}
	public String getCoinName() {
		return coinName;
	}
	public int getCoinRanRange() {
		return coinRanRange;
	}
	public int getCoinRanStart() {
		return coinRanStart;
	}
	public boolean isCoinDel() {
		return coinDel;
	}
	public int getCoinValue() {
		return coinValue;
	}
}
