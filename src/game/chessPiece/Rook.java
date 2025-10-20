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
 *This program create a Rook and set the rules that the piece have to respect
 *
 * @author smadja
 *
 */
@SuppressWarnings("serial")
public class Rook extends Piece{
	/**
	 * List of Coord , that contains each moves that the piece can do for this position 
	 */
	private List<Coord> Moves= new ArrayList<Coord>() ;
	/**
	 * Attribute for checking if the move is possible or not
	 */
	private int possible=1;
	/**
	 * Initialize the value of the rook when it is created (constructor)
	 * @param chess  set on which chessboard the piece is
	 * @param col set the color of the piece
	 * @param place set the position of the piece
	 * @throws IllegalPosition throw an error if the piece is set out of the board or if there is someting else wrong during the settings
	 */
	public Rook (Chessboard chess, Color col,Coord place) throws IllegalPosition {
		super(chess,col,place);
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
	private int checkrec5(Coord place, Coord c, int possible, int side) throws IllegalPosition, IllegalMove {
		 if (c.getx()==place.getx()&&c.gety()==place.gety()) {
			return 1;
		}else if ((place.getx()+1<9 && place.getx()+1>0)&&(place.gety()==c.gety())&&(chess.IsOccupied(new Coord(place.getx()+1,place.gety()))==true)){ 
			if ((((chess.getcolor(place.getx()+1,place.gety())).equals(Color.Black) && this.col.equals(Color.White)) || (chess.getcolor(place.getx()+1,place.gety())).equals(Color.White) && this.col.equals(Color.Black))&&(c.getx()==place.getx()+1&&c.gety()==place.gety())) {
			return 1;
		}
		} if((place.getx()+1<9 && place.getx()+1>0)&&(place.gety()==c.gety())&&(chess.IsOccupied(new Coord(place.getx()+1,place.gety()))==false)&& (side==5||side==0)){	
			return checkrec5(new Coord(place.getx()+1,place.gety()),c,1,5);
	}else {
				return 0;
			}
		}
	private int checkrec6(Coord place, Coord c, int possible, int side) throws IllegalPosition, IllegalMove {
		 if (c.getx()==place.getx()&&c.gety()==place.gety()) {
			return 1;
		}else if ((place.getx()-1<9 && place.getx()-1>0)&&(place.gety()==c.gety())&&(chess.IsOccupied(new Coord(place.getx()-1,place.gety()))==true)){ 
			if ((((chess.getcolor(place.getx()-1,place.gety())).equals(Color.Black) && this.col.equals(Color.White)) || (chess.getcolor(place.getx()-1,place.gety())).equals(Color.White) && this.col.equals(Color.Black))&&(c.getx()==place.getx()-1&&c.gety()==place.gety())) {	
			return 1;
			}
		}if((place.getx()-1<9 && place.getx()-1>0)&&(place.gety()==c.gety())&&(chess.IsOccupied(new Coord(place.getx()-1,place.gety()))==false)&& (side==6||side==0)){	
			return checkrec6(new Coord(place.getx()-1,place.gety()),c,1,6);
	}else {
				return 0;
			}
		}
	private int checkrec7(Coord place, Coord c, int possible, int side) throws IllegalPosition, IllegalMove {
		 if (c.getx()==place.getx()&&c.gety()==place.gety()) {
			return 1;
		}else if ((place.gety()+1<9 && place.gety()+1>0)&&(place.getx()==c.getx())&&(chess.IsOccupied(new Coord(place.getx(),place.gety()+1))==true)){ 
			if ((((chess.getcolor(place.getx(),place.gety()+1)).equals(Color.Black) && this.col.equals(Color.White)) || (chess.getcolor(place.getx(),place.gety()+1)).equals(Color.White) && this.col.equals(Color.Black))&&(c.getx()==place.getx()&&c.gety()==place.gety()+1)) {
			return 1;
		}
		}if((place.gety()+1<9 && place.gety()+1>0)&&(place.getx()==c.getx())&&(chess.IsOccupied(new Coord(place.getx(),place.gety()+1))==false)&& (side==7||side==0)){	
			return checkrec7(new Coord(place.getx(),place.gety()+1),c,1,7);
	}else {
				return 0;
			}
		}
	private int checkrec8(Coord place, Coord c, int possible, int side) throws IllegalPosition, IllegalMove {
		 if (c.getx()==place.getx()&&c.gety()==place.gety()) {
			return 1;
		}else if ((place.gety()-1<9 && place.gety()-1>0)&&(place.getx()==c.getx())&&(chess.IsOccupied(new Coord(place.getx(),place.gety()-1))==true) ){ 
			if ((((chess.getcolor(place.getx(),place.gety()-1)).equals(Color.Black) && this.col.equals(Color.White)) || (chess.getcolor(place.getx(),place.gety()-1)).equals(Color.White) && this.col.equals(Color.Black))&&(c.getx()==place.getx()&&c.gety()==place.gety()-1)) {
			return 1;
			}
		} if((place.gety()-1<9 && place.gety()-1>0)&&(place.getx()==c.getx())&&(chess.IsOccupied(new Coord(place.getx(),place.gety()-1))==false)&& (side==8||side==0)){	
			return checkrec8(new Coord(place.getx(),place.gety()-1),c,1,8);
		}else {
				return 0;
			}
		}
	/**
	 * Verify if a move is possible and change the position on the chessboard if it is the case
	 */
	public void move(Coord c) throws IllegalPosition,IllegalMove   {
    	this.possible=checkrec5(place,c,possible,0);
		if (this.possible!=1) {
			this.possible=checkrec6(place,c,1,0);
		}
		if (this.possible!=1) {
			this.possible=checkrec7(place,c,1,0);
		}
		if (this.possible!=1) {
			this.possible=checkrec8(place,c,1,0);
		}
		if (this.possible==1 && (c.getx()!=this.place.getx() || c.gety()!=this.place.gety())) {
			this.chess.SetOccupation(this.place, null);
			this.place.change(c.getx(), c.gety());
			this.chess.SetOccupation(this.place, this);
        }
        else {
            throw new IllegalMove();
        }
	}
	
	/**
	 * Return how the piece should be printed on the chessboard depending of it's color
	 */
	public String toString() {
		if (col.equals(Color.Black)) {
			return " Rb";
		}
			return " Rw";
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
		//chess.IsOccupied(c);
    	this.possible=checkrec5(place,c,possible,0);
		if (this.possible!=1) {
			this.possible=checkrec6(place,c,1,0);
		}
		if (this.possible!=1) {
			this.possible=checkrec7(place,c,1,0);
		}
		if (this.possible!=1) {
			this.possible=checkrec8(place,c,1,0);
		}
		if (this.possible==1) {
			return true;
        }
        else {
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
