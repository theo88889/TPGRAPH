package game.chessPiece;

import java.util.ArrayList;
import java.util.List;

import game.Chessboard;
import game.Color;
import game.Coord;
import game.Piece;
import game.boardException.IllegalMove;
import game.boardException.IllegalPosition;
/**
 *This program create a Pawn and set the rules that the piece have to respect
 *
 * @author smadja
 *
 */
@SuppressWarnings("serial")
public class Pawns extends Piece{
	/**
	 * Boolean attribute  to check if it is the first time that the piece has been used
	 */
	protected boolean fturn=true;
	/**
	 * List of Coord , that contains each moves that the piece can do for this position 
	 */
	private List<Coord> Moves= new ArrayList<Coord>() ;
	/**
	 * Initialize the value of the pawn when it is created (constructor)
	 * @param chesse  set on which chessboard the piece is
	 * @param cole set the color of the piece
	 * @param pos set the position of the piece
	 * @throws IllegalPosition throw an error if the piece is set out of the board or if there is someting else wrong during the settings
	 */
	public Pawns(Chessboard chesse, Color cole, Coord pos) throws IllegalPosition {
		super(chesse, cole, pos);
		// TODO Auto-generated constructor stub
	}
	/**
	 * Return the piece's color.
	 * @return Color of the piece
	 */
	public Color getcol() {
		return col;
	}
	/**
	 * Return the piece's position in a Coord type.
	 * @return Coord of the piece
	 */
	public Coord actpos() {
		return place;
	}
	/**
	 * Verify if a move is possible and change the position on the chessboard if it is the case
	 */
	public void move(Coord c) throws IllegalPosition, IllegalMove {
		// TODO Auto-generated method stub
	if (chess.IsOccupied(c)==true && (  (col.equals(Color.Black) && chess.getpiece(c.getx(), c.gety()).getcol().equals(Color.White)  && c.gety()==place.gety()-1 && (c.getx()==place.getx()-1||c.getx()==place.getx()+1) )|| (col.equals(Color.White) && chess.getpiece(c.getx(), c.gety()).getcol().equals(Color.Black)  && c.gety()==place.gety()+1 && (c.getx()==place.getx()-1||c.getx()==place.getx()+1) ) ) ) {
		this.chess.SetOccupation(this.place, null);
		this.place.change(c.getx(), c.gety());
		this.chess.SetOccupation(this.place, this);
		fturn=false;
	}
	else if (   (((c.getx()==place.getx())&&  (c.gety()==place.gety()+2)&& col.equals(Color.White))|| ((c.getx()==place.getx())&&  (c.gety()==place.gety()-2)&& col.equals(Color.Black))) && this.fturn==true && chess.IsOccupied(c)==false ) {
		if (((((c.getx()== place.getx())&&(c.gety()+1== place.gety()-1) && col.equals(Color.Black) && chess.IsOccupied(new Coord(c.getx(),c.gety()+1))==false)||((c.getx()== place.getx())&&(c.gety()-1== place.gety()+1)) && col.equals(Color.White)&& chess.IsOccupied(new Coord(c.getx(),c.gety()-1))==false))) {
			this.chess.SetOccupation(this.place, null);
			this.place.change(c.getx(), c.gety());
			this.chess.SetOccupation(this.place, this);
			fturn=false;
		}else {
			throw new IllegalMove();
		}
		
	}
	else if((((c.getx()== place.getx())&&(c.gety()== place.gety()-1) && col.equals(Color.Black) ||((c.getx()== place.getx())&&(c.gety()== place.gety()+1)) && col.equals(Color.White))&& chess.IsOccupied(c)==false))  {
			this.chess.SetOccupation(this.place, null);
			this.place.change(c.getx(), c.gety());
			this.chess.SetOccupation(this.place, this);
			fturn=false;
    }else {
        	throw new IllegalMove();
    	}
	}

	
	/**
	 * Return how the piece should be printed on the chessboard depending of it's color
	 */
	public String toString() {
		if (col.equals(Color.Black)) {
			return " Pb";
		}
			return " Pw";
	}

	/*----------------------------------this is a test ------------------------------------*/	
	/**
	 * Check if the position asked is possible to reach
	 * @param c Coord to check if it can be reached
	 * @return Boolean to explain if the position asked can be reached by this piece
	 * @throws IllegalPosition if the Coord asked is out of the chessboard
	 * @throws IllegalMove if the piece can't do this move 
	 */
	public boolean checkm(Coord c) throws IllegalPosition,IllegalMove   {
		if (chess.IsOccupied(c)==true && (  (col.equals(Color.Black) && chess.getpiece(c.getx(), c.gety()).getcol().equals(Color.White)  && c.gety()==place.gety()-1 && (c.getx()==place.getx()-1||c.getx()==place.getx()+1) )|| (col.equals(Color.White) && chess.getpiece(c.getx(), c.gety()).getcol().equals(Color.Black)  && c.gety()==place.gety()+1 && (c.getx()==place.getx()-1||c.getx()==place.getx()+1) ) ) ) {
			return true;
		}
		else if (   (((c.getx()==place.getx())&&  (c.gety()==place.gety()+2)&& col.equals(Color.White))|| ((c.getx()==place.getx())&&  (c.gety()==place.gety()-2)&& col.equals(Color.Black))) && this.fturn==true && chess.IsOccupied(c)==false ) {
			if (((((c.getx()== place.getx())&&(c.gety()+1== place.gety()-1) && col.equals(Color.Black) && chess.IsOccupied(new Coord(c.getx(),c.gety()+1))==false)||((c.getx()== place.getx())&&(c.gety()-1== place.gety()+1)) && col.equals(Color.White)&& chess.IsOccupied(new Coord(c.getx(),c.gety()-1))==false))) {
				return true;
			}else {
				return false;
			}
			
		}
		else if((((c.getx()== place.getx())&&(c.gety()== place.gety()-1) && col.equals(Color.Black) ||((c.getx()== place.getx())&&(c.gety()== place.gety()+1)) && col.equals(Color.White))&& chess.IsOccupied(c)==false))  {
			return true;
	    }else {
	    	return false;
	    	}
		}
/*-------------------------------------------------------------------------------------------------*/	


	/**
	 * Add in a list all the possible moves from the actual position of this piece (including eating an piece)
	 */
	public  List<Coord> legalMove() {
		Moves.clear();
		boolean ch=false;
		// TODO Auto-generated method stub
		for (int i=0;i<8;i++) {
			for (int j=0;j<8;j++) {
				try {
					ch= checkm( new Coord(i+1,j+1) );
				} catch (IllegalPosition | IllegalMove e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				if(this.place.getx()==i+1 && this.place.gety()==j+1 ) {
					Moves.add(new Coord(i+1,j+1));
				}
				if (ch==true){
					Moves.add(new Coord(i+1,j+1));
				}
				
			}
		}
		return Moves;
	}


}


