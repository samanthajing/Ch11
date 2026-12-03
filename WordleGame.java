public class WordleGame {
	private String secret;
	private int guessesLeft;
	private boolean solved;
	
	public WordleGame(String secret) {
		this.secret = secret;
		guessesLeft = 6;
		solved = false;
	}
	public int getGuessesLeft() {
		return guessesLeft;
	}
	public boolean getisSolved() {
		return solved;
	}
	public boolean isOver() {
		return solved||guessesLeft==0;
	}
	public String guess(String word) {
        if (isOver()) {
            return "GAME OVER";
        }
        String pattern = "";
        guessLeft--;
        if (word.equals(secret)) {
			solved = true;
		}
        
        
}
