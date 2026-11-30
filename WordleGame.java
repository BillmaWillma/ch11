public class WordleGame{
	private int guessCount;
	private String secret;
	static String guess;
	
	public WordleGame(String secret){
		guessCount = 6;
		this.secret = secret;
	}
	
	public int getGuessesLeft(){
		return guessCount;
	}
	
	public boolean isSolved(){
		return guessCount>=0 && guess.equals(secret);
	}
	
	public boolean isOver(){
		return getGuessesLeft() <= 0 || isSolved();
	}
	
	public String guess(String word){
		String ans = "";
		guess = word;
		guessCount--;
		if(isOver()){
			return " GAME OVER";
		}
		if(word.equals(secret)){
				for(int i=0; i<5; i++){
				if(guess.substring(i, i+1).equals(secret.substring(i, i+1))){
					ans += "G";
				} else if (secret.indexOf(guess.substring(i, i+1)) >=0){
					ans += "Y";
				} else ans += "-";
			}
			return ans + " GAME OVER";
		} 
		else {
			for(int i=0; i<5; i++){
				if(word.substring(i, i+1).equals(secret.substring(i, i+1))){
					ans += "G";
				} else if (secret.indexOf(word.substring(i, i+1)) >=0){
					ans += "Y";
				} else ans += "-";
			}
		}
		return ans;
	}
	
}
