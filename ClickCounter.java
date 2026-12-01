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
