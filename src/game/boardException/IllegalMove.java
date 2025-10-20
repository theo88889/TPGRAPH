package game.boardException;
/**
 * Check if the piece can do the move
 * @author smadja
 *
 */
@SuppressWarnings("serial")
public class IllegalMove extends Exception {
	/**
	 * Error message sent back if something went wrong
	 */
	public IllegalMove() {
		super("This piece Can't do that move!");
	}

}
