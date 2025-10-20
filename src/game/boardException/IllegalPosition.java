package game.boardException;

import game.Coord;
/**
 * Check if the piece will not be outside the board
 * @author smadja
 *
 */
@SuppressWarnings("serial")
public class IllegalPosition extends Exception {
	/**
	 * Coord to store the coordonate of the incorrect move
	 */
	Coord er;
		/**
		 * Error message sent back if something went wrong
		 *  @param c coord that are not correct
		 */
		public IllegalPosition(Coord c) {
			super("out_of_range at the position x:"+c.getx()+" y:"+c.gety());
			er=c;
		}
}
