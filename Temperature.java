public class Temperature{
	private double temp;
	
	public Temperature(double cels){
		temp =cels;
	}
	
	public static Temperature fromFahrenheit(double fah){
		Temperature a = new Temperature((fah -32.0) * 5.0/9.0) ;
		return a;
	}
	
	public String toString(){
		return temp + "C";
	}
	
	public void warm(double n){
		temp +=n;
	}
	
	public double getFahrenheit(){
		return temp * 9/5 +32;
	}
	
	public double getCelsius(){
		return temp;
	}
	
	public boolean equals(Temperature a) {
		return  temp==a.temp;
    }
	
	public boolean warmerThan(Temperature a){
		return temp>a.temp ;
	}
	
	public boolean isFreezing(){
		return temp<=0 ;
	}
	
}

//	Reflection:
//	
//	It tells me that fromFahrenheit is needs a static in its header.
//	I chose a private double instance variable called temp, as I would only ever need it to do comparisons and calculations.
//	It would be a bad idea to try and store both fahrenheit and celsius in an object as java isn't precise in converting them.
//	Meaning that when doing comparisons with converted values, it would not be accurate.
//	Also, to store fahrenheit from fromFahrenheit(double fah), you would need a static variable that would change with each fromFahrenheit object creation.
//	This does not allow individual fahrenheit values to be stored to each object.
//	
