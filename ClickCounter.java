public class ClickCounter{
	private int count, tclick;
	
	
	public ClickCounter (int n){
		count=0;
		tclick = n;
	}
	
	public void click(){
		if(count+1 <= tclick){
			count++;
		}
	}
	
	public int getCount(){
		return count;
	}
	
	public boolean isFull(){
		return count == tclick;
	}
	
	public String toString(){
		return "Count: " + count+"/"+tclick;
	}
	
	public void reset(){
		count = 0;
	}
	
}

//	Reflection:
//	
//	I used an if statement checking if the click count would be less the maximum allowed clicks that can be stored in the object.
//	if it would, add 1 click. Otherwise, no clicks would be added.
//	The second println(door.isFull()) and println(door) gave this away.
//	Count cannot be static because gym and door both have their separate count instance variables.
//	If count was static, it'd be the same for every object, which is not what the terminal printed in the last line.
//	
