package game;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import game.boardException.IllegalMove;
import game.boardException.IllegalPosition;
import game.boardException.Illegalturn;
import game.chessPiece.Bishop;
import game.chessPiece.King;
import game.chessPiece.Knight;
import game.chessPiece.Pawns;
import game.chessPiece.Queen;
import game.chessPiece.Rook;
/**
 *This class is the chessboard were the game is played  
 *
 * @author smadja
 *
 */
public class Chessboard  implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -5256260116175782560L;
	/**
	 * Matrix of case attribute which will be used as the chessboard for the games
	 */
	Case [][] board;
	private int i;
	private int j;/*
	private boolean check=false;
	private boolean checkm=false;
	private boolean neturn=true;*/
	/**
	 * List of the moves done that were correct for the white pieces
	 */
	protected ArrayList<String> game = new ArrayList<String>();
	/**
	 * List of the moves done that were correct for the black pieces
	 */
	protected ArrayList<String> gameb = new ArrayList<String>();
	/**
	 * List of the moves done that were correct for both of the pieces, mixing the previous array with printing simultaneously the white and black pieces
	 */
	protected ArrayList<String> gamet = new ArrayList<String>();
	/**
	 * Attribute that helps to know which player's turn it is
	 */
	public int player=1;
	/**
	 * color of the winner stored 
	 */
	public Color winner;
	/**
	 * Generate the matrix of case that will be the chessboard and setting in each case of the matrix a new case.
	 */
	public Chessboard() {
		board= new Case [8][8];
		for (i=0;i<8;i++) {
			for (j=0;j<8;j++) {
				board[i][j]= new Case();
			}
		}
	}
	/**
	 * Instance that help to reset the chessboard and set  which piece is in each case and set to null the other cases
	 */
	public void setboard() {
		try {
			board[3][0].setPiece(new King(this,Color.White, new Coord(4,1)));
			board[4][7].setPiece(new King(this,Color.Black, new Coord(5,8)));
			board[4][0].setPiece(new Queen(this,Color.White, new Coord(5,1)));
			board[3][7].setPiece(new Queen(this,Color.Black, new Coord(4,8)));
			board[2][0].setPiece(new Bishop(this,Color.White, new Coord(3,1)));
			board[5][7].setPiece(new Bishop(this,Color.Black, new Coord(6,8)));
			board[5][0].setPiece(new Bishop(this,Color.White, new Coord(6,1)));
			board[2][7].setPiece(new Bishop(this,Color.Black, new Coord(3,8)));
			board[1][0].setPiece(new Knight(this,Color.White, new Coord(2,1)));
			board[6][7].setPiece(new Knight(this,Color.Black, new Coord(7,8)));
			board[6][0].setPiece(new Knight(this,Color.White, new Coord(7,1)));
			board[1][7].setPiece(new Knight(this,Color.Black, new Coord(2,8)));
			board[0][0].setPiece(new Rook(this,Color.White, new Coord(1,1)));
			board[7][7].setPiece(new Rook(this,Color.Black, new Coord(8,8)));
			board[7][0].setPiece(new Rook(this,Color.White, new Coord(8,1)));
			board[0][7].setPiece(new Rook(this,Color.Black, new Coord(1,8)));
			board[3][1].setPiece(new Pawns(this,Color.White, new Coord(4,2)));
			board[4][6].setPiece(new Pawns(this,Color.Black, new Coord(5,7)));
			board[4][1].setPiece(new Pawns(this,Color.White, new Coord(5,2)));
			board[3][6].setPiece(new Pawns(this,Color.Black, new Coord(4,7)));
			board[2][1].setPiece(new Pawns(this,Color.White, new Coord(3,2)));
			board[5][6].setPiece(new Pawns(this,Color.Black, new Coord(6,7)));
			board[5][1].setPiece(new Pawns(this,Color.White, new Coord(6,2)));
			board[2][6].setPiece(new Pawns(this,Color.Black, new Coord(3,7)));
			board[1][1].setPiece(new Pawns(this,Color.White, new Coord(2,2)));
			board[6][6].setPiece(new Pawns(this,Color.Black, new Coord(7,7)));
			board[6][1].setPiece(new Pawns(this,Color.White, new Coord(7,2)));
			board[1][6].setPiece(new Pawns(this,Color.Black, new Coord(2,7)));
			board[0][1].setPiece(new Pawns(this,Color.White, new Coord(1,2)));
			board[7][6].setPiece(new Pawns(this,Color.Black, new Coord(8,7)));
			board[7][1].setPiece(new Pawns(this,Color.White, new Coord(8,2)));
			board[0][6].setPiece(new Pawns(this,Color.Black, new Coord(1,7)));
			player=1;
			for (i=0;i<8;i++) {
				for (j=2;j<6;j++) {
					board[i][j].setPiece(null);
				}
			}
		} catch (IllegalPosition e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	/**
	 * Instance that print which piece is on the chosen case and what are the possible next moves from this case
	 * @param pose int value that represent the position of the piece
	 */
	public void posmove(int pose) {
		String split;
		split=Integer.toString(pose);
				if(board[Character.getNumericValue(split.charAt(0))-1][Character.getNumericValue(split.charAt(1))-1].getPiece()!=null ) {
				System.out.println(board[Character.getNumericValue(split.charAt(0))-1][Character.getNumericValue(split.charAt(1))-1].getPiece().toString());
				System.out.println(board[Character.getNumericValue(split.charAt(0))-1][Character.getNumericValue(split.charAt(1))-1].getPiece().legalMove());
				}
	}
	/*-----------------------------this is not finished----------------------------*/
	/**
	 * Instance unfinished that will allow to tell if there is a checkmate.
	 * When the instance would be finished, the program will be able to end a game without the need of eating the opponent knight piece
	 */
	public void checkmate() {
		for (i=0;i<8;i++) {
			for (j=0;j<8;j++) {
				if(board[i][j].getPiece()!=null ) {
					System.out.println(board[i][j].getPiece().toString());
					System.out.println(board[i][j].getPiece().legalMove());
				}
			}
		}
	}
	/*------------------------------------------------------------------------------*/
	/**
	 * Check if there is still two kings on the chessboard and return how many left on the chessboard.
	 * @return the number of kings left on the chessboard
	 */
	public int wintest() {
		int result=0;
		for (i=0;i<8;i++) {
			for (j=0;j<8;j++) {
				if(board[i][j].getPiece()!=null) {
					if(board[i][j].getPiece().toString()==" Kw"||board[i][j].getPiece().toString()==" Kb") {
						result++;
						winner=board[i][j].getPiece().getcol();
				}
				}
		}
	}
		return result;
	}
	/**
	 * Instance that the user will use on the main program to do a move, it can check if the move is legal and inside the chessboard.
	 * It can also check if it is one of the actual player pieces.
	 * @param acte int value written by the current player to move
	 * @throws Illegalturn  send an exception if the player try to use the opponent piece.
	 */
	public void domove(int acte) throws Illegalturn {
		String move;
		move=Integer.toString(acte);
		Coord act=new Coord(Character.getNumericValue(move.charAt(0)),Character.getNumericValue(move.charAt(1)));
		Coord targ=new Coord(Character.getNumericValue(move.charAt(2)),Character.getNumericValue(move.charAt(3)));
		Movable m;
		m= board[act.getx()-1][act.gety()-1].getPiece();
		try {
			if ((this.getcolor(act.getx(), act.gety()).equals(Color.White)&&player==1) || (this.getcolor(act.getx(), act.gety()).equals(Color.Black)&&player==-1)) {
			m.move(targ);
			if ((this.getcolor(targ.getx(), targ.gety()).equals(Color.White)&&player==1) && ((game.size()!=0 && game.get(game.size()-1)!=String.valueOf(act.getx())+String.valueOf(act.gety())+String.valueOf(targ.getx())+String.valueOf(targ.gety())) || game.size()==0)) {
				game.add(String.valueOf(act.getx())+String.valueOf(act.gety())+String.valueOf(targ.getx())+String.valueOf(targ.gety()));
				this.player*=-1;
			}else if ((this.getcolor(targ.getx(), targ.gety()).equals(Color.Black)&&player==-1)&&gameb.size()==0 || (gameb.size()!=0 && gameb.get(gameb.size()-1)!=String.valueOf(act.getx())+String.valueOf(act.gety())+String.valueOf(targ.getx())+String.valueOf(targ.gety()))){
				gameb.add(String.valueOf(act.getx())+String.valueOf(act.gety())+String.valueOf(targ.getx())+String.valueOf(targ.gety()));
				this.player*=-1;
			}
			}else {
				throw new Illegalturn(player);				
			}
		} catch (IllegalPosition | IllegalMove e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	/**
	 * Instance that write in a text file the moves done during a game
	 */
	public void settxt() {
		int length1;
		int length2;
		length1=game.size();
		length2=gameb.size();
		if(length1<length2) {
			gamet.clear();
			for(int k=0;k<game.size();k++) {
				gamet.add(game.get(k)+" "+gameb.get(k));
			}
			gamet.add("     "+gameb.get(gameb.size()-1));
			
		}else if (length1>length2) {
			gamet.clear();
			for(int k=0;k<gameb.size();k++) {
				gamet.add(game.get(k)+" "+gameb.get(k));
			}
			gamet.add(game.get(game.size()-1));
			
		}else if (length1==length2) {
			gamet.clear();
			for(int k=0;k<game.size();k++) {
				gamet.add(game.get(k)+" "+gameb.get(k));
			}
		}
		FileWriter writer;		
		try {
			writer = new FileWriter("gamemoves.txt");
			for(int k=0;k<gamet.size();k++ ) {
				  writer.write(gamet.get(k)+ System.lineSeparator());
				}
				writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}
	/**
	 * Clear all the list used for the text file 
	 */
	public void clarl() {
		this.game.clear();
		this.gameb.clear();
		this.gamet.clear();
	}
	/**
	 * Erase the txt file if the players don't want to play the previous game or if one of the player win
	 */
	public void deltxt() {
		File f= new File("gamemoves.txt");
		f.delete();
	}
	/**
	 * Helps to get the color of the piece on a specific case in the chessboard
	 * @param x  position of the piece on the x axis
	 * @param y position of the piece on the y axis
	 * @return the color of the piece if there is one
	 * @throws IllegalPosition exception thrown if it is out of the chessboard
	 */
	public Color getcolor(int x, int y) throws IllegalPosition {
		Movable m;
		m= board[x-1][y-1].getPiece();
		return m.getcol();
	}
	/**
	 * Help to know the information about the pieces at a specific coordinate
	 * @param x position of the piece on the x axis
	 * @param y position of the piece on the y axis
	 * @return return the piece information stored in the case
	 * @throws IllegalPosition exception thrown if the coordinate are outside the chessboard
	 */
	public Movable getpiece(int x, int y) throws IllegalPosition {
		return board[x-1][y-1].getPiece();
	}
	/**
	 * Instance that check if there is a piece or not at the specified position
	 * @param pos coordinate to check 
	 * @return return true if the case is not null.
	 * @throws IllegalPosition exception thrown if the coordinate to check are outside the chessboard
	 */
	public boolean IsOccupied(Coord pos) throws IllegalPosition {
		if (pos.getx()<1 || pos.getx()>8||pos.gety()>8||pos.gety()<1) {
			throw new IllegalPosition(pos);
		}
		return board[pos.getx()-1][pos.gety()-1].isOccupied();
	}
	/**
	 * Instance that set the the piece on a specific part of the chessboard, can also set null to the case were the piece left
	 * @param pos Coordinate of the case targeted for the action to do
	 * @param piece Piece that have to be set on the case (can be null to say that there is no piece)
	 * @throws IllegalPosition exception thrown if the coordinate chosen is outside the chessboard
	 * @throws IllegalMove exception thrown if the coordinate chosen is not possible for the piece
	 */
	public void SetOccupation(Coord pos,Movable piece) throws IllegalPosition, IllegalMove {
		if (pos.getx()<1 || pos.getx()>8||pos.gety()>8||pos.gety()<1) {
			throw new IllegalPosition(pos);
		}
		board[pos.getx()-1][pos.gety()-1].setPiece(piece);
	}
	/**
	 * check if a text file of a previous game exists.
	 * It can also re-do the moves stored in the text file
	 * @return true if the text file exist , otherwise , it does return false
	 */
	public boolean readlist() {
		this.setboard();
		BufferedReader reader;
		this.setboard();
		if(new File("/home/smadja/eclipse-workspace/Tp2//gamemoves.txt").exists()) {
			try {
				reader = new BufferedReader(new FileReader("gamemoves.txt"));
				String line = reader.readLine();
				while (line != null) {
					if(line.charAt(0)!=' ') {
						try {
							this.domove(Integer.valueOf(String.valueOf(line.charAt(0))+String.valueOf(line.charAt(1)+String.valueOf(line.charAt(2)+String.valueOf(line.charAt(3))))));
							this.settxt();
						} catch (NumberFormatException | Illegalturn e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
					if(line.length()>5) {
						try {
							this.domove(Integer.valueOf(String.valueOf(line.charAt(5))+String.valueOf(line.charAt(6)+String.valueOf(line.charAt(7)+String.valueOf(line.charAt(8))))));
							this.settxt();
						} catch (NumberFormatException | Illegalturn e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
					// read next line
					line = reader.readLine();				
				}
				reader.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			return true;
		}else {
			return false;
		}
	}
	/**
	 * Instance that help to print the chessboard on the console.
	 */
	public void printboard() {
		System.out.println("  ----------------------------------------");
		for(i=board.length-1;i>=0;i--) {
			System.out.print((i+1)+"|");
			
			for (j=0;j<board.length;j++) {

				if (board[j][i].isOccupied()) {
					System.out.print(board[j][i].getPiece() + " |");
				}
				else {
					System.out.print("    |");
				}
			}
			System.out.println();
			System.out.println("  ----------------------------------------");
		}
		System.out.println("    1    2    3    4    5    6    7    8  ");
		System.out.println();
	}
}