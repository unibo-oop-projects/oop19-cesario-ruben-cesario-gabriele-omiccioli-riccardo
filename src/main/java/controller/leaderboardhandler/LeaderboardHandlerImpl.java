package controller.leaderboardhandler;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;
import model.ship.PlayerShip.PlayerScore;

/**
 * 
 * @author Ruben
 *
 */
public class LeaderboardHandlerImpl implements Serializable, LeaderboardHandler {

	private static final int SIZE = 10;
	private static final long serialVersionUID = -2523894108677105048L;
	private List<PlayerScore> leaderboard;
	private final PlayerScore playerScore; 
	
	public LeaderboardHandlerImpl() {
		this.playerScore = new PlayerScore();
        this.leaderboard = new ArrayList<>();
        //TODO: RIMUOVERE
        this.leaderboard.add(new PlayerScore(1500, 3, "Marco"));
        this.leaderboard.add(new PlayerScore(100, 1, "Luigi"));
        this.leaderboard.add(new PlayerScore(13000, 20, "Franco"));
        this.leaderboard.add(new PlayerScore(4000, 5, "Giovanna"));
        this.leaderboard.add(new PlayerScore(500, 2, "Francesco"));
        this.leaderboard.add(new PlayerScore(3000, 4, "Riccardo"));
        this.leaderboard.add(new PlayerScore(2500, 4, "Giovanna"));
        this.leaderboard.add(new PlayerScore(200, 1, "Ashley"));
        this.leaderboard.add(new PlayerScore(10, 1, "Luna"));
        this.leaderboard.add(new PlayerScore(5, 0, "Perdente"));
	}
	
	/**
	 * Try to save the score of the player in an external file.
     * If the score isn't in the top ten scores ever it will not be saved.
	 * @param score
	 * @param levelBeaten
	 * @param name
	 */
	@Override
	public void save(int score, int levelBeaten, String name) {
	    System.out.println("Creato file");
	    //TODO: SISTEMARE
	    this.playerScore.setTotalScore(score);
	    this.playerScore.setLevelBeaten(levelBeaten);
	    this.playerScore.setPlayerName(name);
	    //TODO: SISTEMARE
		if (oneOfBest(playerScore)) {
			this.leaderboard.add(playerScore);
			sort();
			try {
		         ObjectOutputStream writer = new ObjectOutputStream(new FileOutputStream("src\\main\\data\\leaderboard.ser"));
		         for (PlayerScore leaderboardScore : this.leaderboard) {
		        	 writer.writeObject(leaderboardScore);
		         }
		         writer.close();
		      } catch (IOException i) {
		         i.printStackTrace();
		      }
		}
	}
	
	/**
	 * Sort the elements of the leaderboard by score in descending order, eventually removing excess element.
	 */
	private void sort() {
	    System.out.println("Ordinato Lista");
		Collections.sort(this.leaderboard, new Comparator<PlayerScore>() {
			@Override
			public int compare(PlayerScore p1, PlayerScore p2) {
				return p2.getTotalScore()-p1.getTotalScore();
			}
		});
		if (this.leaderboard.size() > SIZE) this.leaderboard.remove(this.leaderboard.size()-1);
	}

	/**
	 * Check if the player's score is higher than one of the leaderboard.
	 * @param score
	 * @return true if the player's score is higher than one of the leaderboard.
	 */
	private boolean oneOfBest(PlayerScore score) {
	    System.out.println("Comparato Punteggi");
		return this.leaderboard.stream()
							   .filter(leaderboardScore -> leaderboardScore.getTotalScore() >= score.getTotalScore())
							   .count() < SIZE;
	}
	
	/**
	 * Return a list containing all elements of the leaderboard.
	 * @return a list containing all elements of the leaderboard.
	 */
	@Override
	public List<PlayerScore> getLeaderboard() {
	    System.out.println("Letto da file");
	    try {
	         ObjectInputStream reader = new ObjectInputStream(new FileInputStream("src\\main\\data\\leaderboard.ser"));
	         //TODO: SI PUO' FARE MEGLIO?
             while (reader.read() != -1) {
                 this.leaderboard.add((PlayerScore) reader.readObject());
             }
             reader.close();
		}catch (ClassNotFoundException e) {
		    e.printStackTrace();
        }
		catch (IOException i) {
		    i.printStackTrace();
		}
		return this.leaderboard;
	}
}
