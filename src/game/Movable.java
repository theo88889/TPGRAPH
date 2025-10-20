package game;

import java.util.List;

import game.boardException.IllegalMove;
import game.boardException.IllegalPosition;
/**
 *This program is an interface to helps to change the type of piece you want to play with more easily (ex: changing chess pieces by checkers pieces 
 *
 * @author smadja
 *
 */
public interface Movable  {
/**
 * Set the command that the interface have to search in the pieces class and give them
 * @param c Coord that the piece will receive for a move
 * @throws IllegalPosition exception throw if the coord are out of the board
 * @throws IllegalMove exception throw if the coord are not possible to reach by the piece
 */
	public void move(Coord c) throws IllegalPosition,IllegalMove ;
/**
 * search for the command in the piece class to check the color of the piece
 * @return the color of the piece
 */
	public Color getcol();
	/**
	 * search the possible moves that the piece can do from their actual position
	 * @return a list of coord that show the moves that they can do
	 */
	public List<Coord> legalMove();

}
