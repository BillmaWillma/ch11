public class Temperature{
	private double ctemp;
	private static double ftemp;
	
	public Temperature(double cels){
		ctemp =cels;
	}
	
	public static Temperature fromFahrenheit(double fah){
		ftemp = fah;
		Temperature a = new Temperature((ftemp -32.0) * 5.0/9.0) ;
		return a;
	}
	
	public String toString(){
		return ctemp + "C";
	}
	
	public void warm(double n){
		ctemp +=n;
	}
	
	public double getFahrenheit(){
		return ctemp * 9/5 +32;
	}
	
	public double getCelsius(){
		return ctemp;
	}
	
	public boolean equals(Temperature a) {
		return  ctemp==a.ctemp || ftemp==a.ftemp;
    }
	
	public boolean warmerThan(Temperature a){
		return ctemp>a.ctemp || ftemp>a.ftemp;
	}
	
	public boolean isFreezing(){
		return ctemp<=0 || (ftemp -32) * 5/9 <=0;
	}
	
}
