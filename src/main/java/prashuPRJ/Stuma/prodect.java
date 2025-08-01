package prashuPRJ.Stuma;

public class prodect {
	private long proId;
	private String proName;
	private double proPrice;
	private double proRati;
	private double proQty;
	public long getProId() {
		return proId;
	}
//	public void setProId(long proId,String proName,double proPrice,double proRati,double proQty) {
//		this.proId = proId;
//		this.proName = proName;
//		this.proPrice = proPrice;
//		this.proRati = proRati;
//		this.proQty = proQty;
//	}
//	public String getProName() {
//		return proName proPrice;
//		return proRati;
//		return proQty;
//	}
	
	
	public prodect(long proId, String proName, double proPrice, double proRati, double proQty) {
		super();
		this.proId = proId;
		this.proName = proName;
		this.proPrice = proPrice;
		this.proRati = proRati;
		this.proQty = proQty;
		System.out.println((int)(proPrice*proQty)       );
	}
	
	@Override
	public String toString() {
		return "prodect [proId=" + proId + ", proName=" + proName + ", proPrice=" + proPrice + ", proRati=" + proRati
				+ ", proQty=" + proQty + "]";
	}
	
	
	
	
	
	
	
	

	

}
