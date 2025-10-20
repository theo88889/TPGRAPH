package game;

import java.io.Serializable;
import java.util.List;
import game.boardException.IllegalMove;
import game.boardException.IllegalPosition;
/**
 *This program helps to create a new pieces class with the instruction that the new class should respect
 *This is a safety to be sure that the pieces created after this class contains at least the minimum number of attribute
 *
 * @author smadja
 *
 */
public abstract class Piece implements Movable,Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 688607335880735261L;
	/**
	 * Chessboard were the piece should be set
	 */
	protected Chessboard chess;
	/**
	 * Coord format that the piece should respect
	 */
	protected Coord place;
	/**
	 * Color format that the piece have to use
	 */
	protected Color col;
	/**
	 * Super class that the created pieces have to respect
	 * @param chesse chessboard class that the piece will use
	 * @param cole piece's color 
	 * @param pos piece's position
	 * @throws IllegalPosition check if we do not set the piece outside of the chessboard
	 */
	public Piece(Chessboard chesse,Color cole, Coord pos) throws IllegalPosition{
		chess=chesse;
		col=cole;
		place=pos;
		try {
			chess.SetOccupation(place, this);
		} catch ( IllegalMove e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	/**
	 * Class that a piece should have for moving the pieces
	 */
	public abstract void move(Coord c) throws IllegalPosition,IllegalMove ;
	/**
	 * Class that a piece should have for getting the color of the pieces
	 */
	public abstract Color getcol();
	/**
	 * Class that a piece should have for knowing the list of next move possible
	 */
	public abstract List<Coord> legalMove();
	/**
	 * Class that a piece should have for printing which piece it is on the chessboard
	 */
	public String toString() {
		
		return "..";
	}
}
