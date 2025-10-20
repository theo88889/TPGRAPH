package appli;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import game.Chessboard;
import game.Coord;
import game.boardException.IllegalPosition;
import game.boardException.Illegalturn;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Paint;
import javafx.stage.Stage;
/**
 * Chess game graphic which you can adapt the window size (within a certain limit).
 * The game allow to show you which turn it is with a square changing color between black and white , if you click on one of the pieces, you can see the possibles moves that piece can do with the green case, if you press one of those green cases, the chess piece will move if it was your turn,
 * if you want to change the piece you want to move, just press anywhere there is not a green case.
 * When one of the kings has been eaten up, the chess game is locked and the square on the corner shows the winner's color, if you want to play again, just press the button reset for reseting the chessboard and the game.
 * If you need to quit a game before the end, you can press the quit button, when you launch a game , an second button appears and let you re load the game you left last time, if you decide to re load , the button disappear and let you continue your game, if you play without pressing the button the previous game will be overwritten and the reload button will still disappear.
 * If there is no previous game saved, the reload button would not appear.
 * The game also have an icon in order to recognize Which application it is on the Taskbar and the app also got a name .
 * 
 * @author smadja
 *
 */
public class graphgame extends Application {
	Canvas unCanvas= new Canvas(900,1920);
	
	private List<Coord> Moves= new ArrayList<Coord>() ;
	int stored=0;
	int r=0;
	int c=0;
	Chessboard chesse=new Chessboard();
	@Override
	public void start(Stage primaryStage) throws Exception {
		chesse.setboard();

        Button button2 = new Button("Re-Load");
        //button2.setGraphic(imageView2);
        //Image image1 = new Image(new FileInputStream("/home/smadja/eclipse-workspace/Tp2/retry.png"));
        //ImageView imageView1 = new ImageView(image1);
        Button button1 = new Button("Reset");
        //button1.setGraphic(imageView1);
		Image imagePieces = new Image(new FileInputStream("/home/smadja/eclipse-workspace/Tp2/ChessPieces.png"));
    	PixelReader reader = imagePieces.getPixelReader();
    	WritableImage Pw = new WritableImage(reader,10, 20, 200, 290);
    	WritableImage Rw = new WritableImage(reader,200, 20, 200, 290);
    	WritableImage Cw = new WritableImage(reader,400, 20, 200, 290);
    	WritableImage Bw = new WritableImage(reader,600, 20, 200, 290);
    	WritableImage Qw = new WritableImage(reader,800, 20, 200, 290);
    	WritableImage Kw = new WritableImage(reader,1000, 10, 200, 300);
    	WritableImage Kb = new WritableImage(reader,30, 290+30+15, 200, 301);
    	WritableImage Qb = new WritableImage(reader,210, 290+30+15, 200, 301);
    	WritableImage Bb = new WritableImage(reader,410, 290+30+15, 200, 301);
    	WritableImage Cb = new WritableImage(reader,610, 290+30+15, 200, 301);
    	WritableImage Rb = new WritableImage(reader,810, 290+30+15, 200, 301);
    	WritableImage Pb = new WritableImage(reader,1010, 290+30+15, 200, 301);
		primaryStage.getIcons().add(Kw);
		primaryStage.setTitle("Chess game");
		updateBoard(primaryStage,stored,r,c,Pw,Rw,Cw,Bw,Qw,Kw,Kb,Qb,Bb,Cb,Rb,Pb,button1,button2);
		primaryStage.setMinWidth(300);
		primaryStage.setMaxWidth(900);
		primaryStage.setMinHeight(primaryStage.getWidth()+(primaryStage.getWidth()/8)*2);
		primaryStage.setMaxHeight(primaryStage.getWidth()+(primaryStage.getWidth()/8)*2);
    	if(readser()==null) {
			button2.setDisable(true);
			button2.setVisible(false);
    	}else {
			button2.setDisable(false);
			button2.setVisible(true);
    	}
        button2.setOnAction(e-> {
        	if(readser().equals(null)) {
        		try {
					updateBoard(primaryStage,stored,r,c,Pw,Rw,Cw,Bw,Qw,Kw,Kb,Qb,Bb,Cb,Rb,Pb,button1,button2);
				} catch (FileNotFoundException | IllegalPosition e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
        	}else {
	        	chesse=null;
        		chesse=readser();
    			button2.setDisable(true);
    			button2.setVisible(false);
	        	
				try {
					updateBoard(primaryStage,stored,r,c,Pw,Rw,Cw,Bw,Qw,Kw,Kb,Qb,Bb,Cb,Rb,Pb,button1,button2);
					primaryStage.setMinHeight(primaryStage.getWidth()+(primaryStage.getWidth()/8)*2);
					primaryStage.setMaxHeight(primaryStage.getWidth()+(primaryStage.getWidth()/8)*2);
				} catch (FileNotFoundException | IllegalPosition e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
        	}
       });
        button1.setOnAction(e-> {
        	 chesse.setboard();
			button2.setDisable(true);
			button2.setVisible(false);

        	 if(chesse.player==-1) {
        		 chesse.player*=-1;
        	 }
        	 delseri();
 			try {
				updateBoard(primaryStage,stored,r,c,Pw,Rw,Cw,Bw,Qw,Kw,Kb,Qb,Bb,Cb,Rb,Pb,button1,button2);
				primaryStage.setMinHeight(primaryStage.getWidth()+(primaryStage.getWidth()/8)*2);
				primaryStage.setMaxHeight(primaryStage.getWidth()+(primaryStage.getWidth()/8)*2);
			} catch (FileNotFoundException | IllegalPosition e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
        });
		
		primaryStage.widthProperty().addListener((obs, oldVal, newVal) -> {
		     // Do whatever you want
			try {
				updateBoard(primaryStage,stored,r,c,Pw,Rw,Cw,Bw,Qw,Kw,Kb,Qb,Bb,Cb,Rb,Pb,button1,button2);
				primaryStage.setMinHeight(primaryStage.getWidth()+(primaryStage.getWidth()/8)*2);
				primaryStage.setMaxHeight(primaryStage.getWidth()+(primaryStage.getWidth()/8)*2);
			} catch (FileNotFoundException | IllegalPosition e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});
		primaryStage.heightProperty().addListener((obs, oldVal, newVal) -> {
		     // Do whatever you want
			try {
				updateBoard(primaryStage,stored,r,c,Pw,Rw,Cw,Bw,Qw,Kw,Kb,Qb,Bb,Cb,Rb,Pb,button1,button2);
				primaryStage.setMinHeight(primaryStage.getWidth()+(primaryStage.getWidth()/8)*2);
				primaryStage.setMaxHeight(primaryStage.getWidth()+(primaryStage.getWidth()/8)*2);
			} catch (FileNotFoundException | IllegalPosition e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});
		
		unCanvas.setOnMouseClicked(e->{
			if(chesse.wintest()==2) {
			try {
				if (stored==0) {
					try {
						updateBoard(primaryStage,stored,r,c,Pw,Rw,Cw,Bw,Qw,Kw,Kb,Qb,Bb,Cb,Rb,Pb,button1,button2);
						primaryStage.setMinHeight(primaryStage.getWidth()+(primaryStage.getWidth()/8)*2);
						primaryStage.setMaxHeight(primaryStage.getWidth()+(primaryStage.getWidth()/8)*2);
					} catch (FileNotFoundException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				if(chesse.getpiece((int)(((e.getX()/(primaryStage.getWidth()))*8)+1), (int)(((e.getY()/(primaryStage.getWidth()))*8)+1))!=null ) {	
				chesse.posmove((int)(((e.getX()/(primaryStage.getWidth()))*8)+1)*10+(int)(((e.getY()/(primaryStage.getWidth()))*8)+1));
				stored=((int)(((e.getX()/(primaryStage.getWidth()))*8)+1)*10+(int)(((e.getY()/(primaryStage.getWidth()))*8)+1));
				r=(int)(((e.getX()/(primaryStage.getWidth()))*8)+1);
				c=(int)(((e.getY()/(primaryStage.getWidth()))*8)+1);
				}
				}else {
					try {
						chesse.domove(stored*100+((int)(((e.getX()/(primaryStage.getWidth()))*8)+1)*10+(int)(((e.getY()/(primaryStage.getWidth()))*8)+1)));
						saveser(chesse);
						button2.setDisable(true);
						button2.setVisible(false);
					} catch (Illegalturn e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					stored=0;
					r=0;
					c=0;
				}
			} catch (IllegalPosition e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			try {
				updateBoard(primaryStage,stored,r,c,Pw,Rw,Cw,Bw,Qw,Kw,Kb,Qb,Bb,Cb,Rb,Pb,button1,button2);
				primaryStage.setMinHeight(primaryStage.getWidth()+(primaryStage.getWidth()/8)*2);
				primaryStage.setMaxHeight(primaryStage.getWidth()+(primaryStage.getWidth()/8)*2);
			} catch (FileNotFoundException | IllegalPosition e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			if(chesse.wintest()==1) {
				delseri();
				chesse.player*=-1;
				button2.setDisable(true);
				button2.setVisible(false);

				try {
					updateBoard(primaryStage,stored,r,c,Pw,Rw,Cw,Bw,Qw,Kw,Kb,Qb,Bb,Cb,Rb,Pb,button1,button2);
				} catch (FileNotFoundException | IllegalPosition e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		
			}else {
				try {
					updateBoard(primaryStage,stored,r,c,Pw,Rw,Cw,Bw,Qw,Kw,Kb,Qb,Bb,Cb,Rb,Pb,button1,button2);
				} catch (FileNotFoundException | IllegalPosition e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		});
		updateBoard(primaryStage,stored,r,c,Pw,Rw,Cw,Bw,Qw,Kw,Kb,Qb,Bb,Cb,Rb,Pb,button1,button2);
		primaryStage.setMinHeight(primaryStage.getWidth()+(primaryStage.getWidth()/8)*2);
		primaryStage.setMaxHeight(primaryStage.getWidth()+(primaryStage.getWidth()/8)*2);
	}
	/**
	 * This function allow to refresh the chess-board.
	 * @param primaryStage the chess-board scene
	 * @param stored remembers the position of the case chosen the first time and for doing the move 
	 * @param x 
	 * @param y
	 * @param Pw Image of the white pawn
	 * @param Rw Image of the white rook
	 * @param Cw Image of the white knight
	 * @param Bw Image of the white bishop
	 * @param Qw Image of the white queen
	 * @param Kw Image of the white king
	 * @param Kb Image of the black king
	 * @param Qb Image of the black queen
	 * @param Bb Image of the black bishop
	 * @param Cb Image of the black knight
	 * @param Rb Image of the black rook
	 * @param Pb Image of the black pawn
	 * @param button1 Reset button
	 * @param button2 Re load button
	 * @throws FileNotFoundException exception if there is no file
	 * @throws IllegalPosition exception about the position of the piece
	 */
	private void updateBoard(Stage primaryStage,int stored,double x,double y,WritableImage Pw,WritableImage Rw,WritableImage Cw,WritableImage Bw,WritableImage Qw,WritableImage Kw,WritableImage Kb,WritableImage Qb,WritableImage Bb,WritableImage Cb,WritableImage Rb,WritableImage Pb,Button button1, Button button2) throws FileNotFoundException, IllegalPosition
	{
		unCanvas.getGraphicsContext2D().setFill(Paint.valueOf("grey"));
		unCanvas.getGraphicsContext2D().fillRect(0,0,primaryStage.getWidth(), (primaryStage.getWidth()+(primaryStage.getWidth()/8)*2));
		boolean color = true;
		for(int row =0; row<8;row++){
			for(int col = 0;col<8;col++){
				if(color){
					if(stored==0) {
						unCanvas.getGraphicsContext2D().setFill(Paint.valueOf("brown"));
					}else {
						Moves=chesse.getpiece(r,c).legalMove();
						unCanvas.getGraphicsContext2D().setFill(Paint.valueOf("brown"));
					}
				}
				else {
					if(stored==0) {
						unCanvas.getGraphicsContext2D().setFill(Paint.valueOf("beige"));
					}else {
						Moves=chesse.getpiece(r,c).legalMove();
						unCanvas.getGraphicsContext2D().setFill(Paint.valueOf("beige"));
					}
				}
				if(stored!=0) {
					for(int k=0;k<Moves.size();k++) {
						if(Moves.get(k).getx()==row+1 && Moves.get(k).gety()==col+1 ) {
							unCanvas.getGraphicsContext2D().setFill(Paint.valueOf("green"));
						}
					}
				}
				unCanvas.getGraphicsContext2D().fillRect((primaryStage.getWidth()/8)*row, (primaryStage.getWidth()/8)*col, (primaryStage.getWidth()/8), (primaryStage.getWidth()/8));
				if(chesse.getpiece(row+1, col+1)!=null ) {

					int enX = (int) ((primaryStage.getWidth()/8)/4+(primaryStage.getWidth()/8)*row);
					int enY = (int) ((primaryStage.getWidth()/8)/5+(primaryStage.getWidth()/8)*col);
					if(chesse.getpiece(row+1, col+1).toString().equals(" Pw")){
						unCanvas.getGraphicsContext2D().drawImage(Pw,enX,enY,(primaryStage.getWidth()/8)/2,(primaryStage.getWidth()/8)/2);
					}
					else if(chesse.getpiece(row+1, col+1).toString().equals(" Rw")){
						unCanvas.getGraphicsContext2D().drawImage(Rw,enX,enY,(primaryStage.getWidth()/8)/2,(primaryStage.getWidth()/8)/2);
					}
					else if(chesse.getpiece(row+1, col+1).toString().equals(" Cw")){
						unCanvas.getGraphicsContext2D().drawImage(Cw,enX,enY,(primaryStage.getWidth()/8)/2,(primaryStage.getWidth()/8)/2);
					}
					else if(chesse.getpiece(row+1, col+1).toString().equals(" Bw")){
						unCanvas.getGraphicsContext2D().drawImage(Bw,enX,enY,(primaryStage.getWidth()/8)/2,(primaryStage.getWidth()/8)/2);
					}
					else if(chesse.getpiece(row+1, col+1).toString().equals(" Qw")){
						unCanvas.getGraphicsContext2D().drawImage(Qw,enX,enY,(primaryStage.getWidth()/8)/2,(primaryStage.getWidth()/8)/2);
					}
					else if(chesse.getpiece(row+1, col+1).toString().equals(" Kw")){
						unCanvas.getGraphicsContext2D().drawImage(Kw,enX,enY,(primaryStage.getWidth()/8)/2,(primaryStage.getWidth()/8)/2);
					}
					else if(chesse.getpiece(row+1, col+1).toString().equals(" Kb")){
						unCanvas.getGraphicsContext2D().drawImage(Kb,enX,enY,(primaryStage.getWidth()/8)/2,(primaryStage.getWidth()/8)/2);
					}
					else if(chesse.getpiece(row+1, col+1).toString().equals(" Qb")){
						unCanvas.getGraphicsContext2D().drawImage(Qb,enX,enY,(primaryStage.getWidth()/8)/2,(primaryStage.getWidth()/8)/2);
					}
					else if(chesse.getpiece(row+1, col+1).toString().equals(" Bb")){
						unCanvas.getGraphicsContext2D().drawImage(Bb,enX,enY,(primaryStage.getWidth()/8)/2,(primaryStage.getWidth()/8)/2);
					}
					else if(chesse.getpiece(row+1, col+1).toString().equals(" Cb")){
						unCanvas.getGraphicsContext2D().drawImage(Cb,enX,enY,(primaryStage.getWidth()/8)/2,(primaryStage.getWidth()/8)/2);
					}
					else if(chesse.getpiece(row+1, col+1).toString().equals(" Rb")){
						unCanvas.getGraphicsContext2D().drawImage(Rb,enX,enY,(primaryStage.getWidth()/8)/2,(primaryStage.getWidth()/8)/2);
					}
					else if(chesse.getpiece(row+1, col+1).toString().equals(" Pb")){
						unCanvas.getGraphicsContext2D().drawImage(Pb,enX,enY,(primaryStage.getWidth()/8)/2,(primaryStage.getWidth()/8)/2);
					}
					
				}
				color = !color;
			}
			color = !color;
		}
		if (chesse.player==1) {
			unCanvas.getGraphicsContext2D().setFill(Paint.valueOf("white"));
		}else {
			unCanvas.getGraphicsContext2D().setFill(Paint.valueOf("black"));
		}
		unCanvas.getGraphicsContext2D().fillRect(primaryStage.getWidth()*0.8,primaryStage.getWidth()+(primaryStage.getWidth()/8)*0.3,primaryStage.getWidth()*0.1,(primaryStage.getWidth()/8)*0.8);
		button1.setMinWidth((primaryStage.getWidth()/8));
		button1.setMaxWidth((primaryStage.getWidth()/8));
		button1.setMinHeight((primaryStage.getWidth()/8)/2);
		button1.setMaxHeight((primaryStage.getWidth()/8)/2);
		button1.setLayoutX((primaryStage.getWidth()/8)/8);
		button1.setLayoutY((primaryStage.getWidth()+(primaryStage.getWidth()/8)*0.4));
		button2.setMinWidth((primaryStage.getWidth()/8));
		button2.setMaxWidth((primaryStage.getWidth()/8));
		button2.setMinHeight((primaryStage.getWidth()/8)/2);
		button2.setMaxHeight((primaryStage.getWidth()/8)/2);
		button2.setLayoutX((primaryStage.getWidth()/8)/8+(primaryStage.getWidth()/8)*1.5);
		button2.setLayoutY((primaryStage.getWidth()+(primaryStage.getWidth()/8)*0.4));
		Group root = new Group(unCanvas,button1,button2);
		primaryStage.setScene(new Scene(root,primaryStage.getWidth(), primaryStage.getWidth()+(primaryStage.getWidth()/8)*2));
		primaryStage.show();
	}
	/**
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		launch(args);
		
	}
	/**
	 *  Allow to save the chess-board in a .ser file
	 * @param chesse the chess-board of the actual game
	 */
	public static void saveser(Chessboard chesse) {
		ObjectOutputStream sortie1;
		try {
			sortie1 = new ObjectOutputStream(new FileOutputStream("board.ser"));
			sortie1.writeObject((Chessboard)chesse);
			sortie1.close();
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
	}
	/**
	 * Check if there is an existing .ser file and if it is the case , return the chess-board in it , if not return null.
	 * @return null if there is no file and the chess-board class saved if it does
	 */
	@SuppressWarnings("resource")
	public static Chessboard readser() {
		if(new File("/home/smadja/eclipse-workspace/Tp2//board.ser").exists()) {
			ObjectInputStream ois = null;try {  try {
					ois = new ObjectInputStream(new FileInputStream("board.ser"));	
					return (Chessboard)ois.readObject();
				} catch (IOException | ClassNotFoundException e) {
				// TODO Auto-generated catch block
				return null;
				}  
			}finally{
		}
	
	}
		return null;
	}
	/**
	 * Erase the existing .ser file
	 */
	public static void delseri() {
		File f= new File("board.ser");
		f.delete();	
	}
	
}

