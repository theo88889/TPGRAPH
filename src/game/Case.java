package game;

import java.io.Serializable;
/**
 *Attribute that stores the pieces in that specific case.
 *It does represent on the case on the chessboard
 *
 * @author smadja
 *
 */
public class Case implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -117045846697123430L;
	/**
	 * Create a piece from the interface movable that will help to store which piece is on this case
	 */
	private Movable piece;
	/**
	 * Set the case as an empty  by setting the piece attribute as null
	 */
	public Case() {
		piece=null;
	}
	/**
	 * Allow to know which piece is stored in that case
	 * @return piece class 
	 */
	public Movable getPiece() {
		return  piece;
	}
	/**
	 * 	Set the new piece in that case
	 * @param piece piece that have to be set in that case
	 */
	public void setPiece(Movable piece) {
	 this.piece =  piece;
	}
	/**
	 * tell if there is a piece or not in that case
	 * @return a boolean , true if there is a piece  and false if it's not the case.
	 */
	public boolean isOccupied() {
		if (this.piece==null) {
			return false;
		}
		return true;	
	}
}
