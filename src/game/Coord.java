package game;

import java.io.Serializable;
/**
 *This class allow to store the position of a piece in the chessboard
 *
 * @author smadja
 *
 */
public class Coord implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 6608361672774832118L;
	/**
	 * position of the piece piece on the x axis private storage attribute
	 */
	private int x;
	/**
	 * position of the piece piece on the y axis private storage attribute
	 */
	private int y;
	/**
	 * Initialize the position of the piece on the chessboard
	 * @param x x position on the x axis
	 * @param y y position on the y axis
	 */
	public Coord(int x, int y) {
		this.x=x;
		this.y=y;
	}
	/**
	 * Allow to change the position saved for the piece
	 * @param i new x position
	 * @param j new y position 
	 */
	public void change(int i, int j) {
		x=i;
		y=j;
		
	}
	/**
	 * allow you to get the value of the attribute x to know the x position of the piece
	 * @return the position of the piece on the x axis in a int value
	 */
	public int getx() {
		return x;
	}
	/**
	 * allow you to get the value of the attribute y to know the y position of the piece
	 * @return the position of the piece on the y axis in a int value
	 */
	public int gety() {
		return y;
	}
	
	/**
	 * return a string that show both the x and y position of the piece in a string 
	 */

	public String toString() {
		return x + ";" + y;
	}
}
