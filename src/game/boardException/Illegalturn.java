package game.boardException;
/**
 * Check if a player do not use one of his opponent 
 * @author smadja
 *
 */
@SuppressWarnings("serial")
public class Illegalturn extends Exception {
	/**
	 * Error message sent back if something went wrong
	 * @param player player that have tried to use the piece of his opponent
	 */
	public Illegalturn(int player) {
		super("This piece isn't yours!");
	}
}
