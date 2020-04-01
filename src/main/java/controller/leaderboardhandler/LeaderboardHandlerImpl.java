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

public class LeaderboardHandlerImpl implements Serializable, LeaderboardHandler {

    private static final long serialVersionUID = -2523894108677105048L;
    private static final int SIZE = 10;

    /**
     * {@inheritDoc}
     */
    @Override
    public void save(final PlayerScore score) {
        final List<PlayerScore> leaderboard = getLeaderboard();
        if (oneOfBest(leaderboard, score)) {
            leaderboard.add(score);
            sort(leaderboard);
            try {
                 final ObjectOutputStream writer = new ObjectOutputStream(new FileOutputStream("src\\main\\data\\leaderboard.ser"));
                 for (final PlayerScore leaderboardScore : leaderboard) {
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
	 * @param leaderboard
	 */
	private void sort(final List<PlayerScore> leaderboard) {
		Collections.sort(leaderboard, new Comparator<PlayerScore>() {
			@Override
			public int compare(final PlayerScore p1, final PlayerScore p2) {
				return p2.getTotalScore() - p1.getTotalScore();
			}
		});
		if (leaderboard.size() > SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
	}

	/**
	 * Check if the player's score is higher than one of the leaderboard.
	 * @param leaderboard
	 * @param score
	 * @return true if the player's score is higher than one of the leaderboard.
	 */
	private boolean oneOfBest(final List<PlayerScore> leaderboard, final PlayerScore score) {
		return leaderboard.stream()
							   .filter(leaderboardScore -> leaderboardScore.getTotalScore() >= score.getTotalScore())
							   .count() < SIZE;
	}
	
	/**
	 * {@inheritDoc}
	 */
	@Override
	public List<PlayerScore> getLeaderboard() {
	    final List<PlayerScore> leaderboard = new ArrayList<>();
	    try {
	         final ObjectInputStream reader = new ObjectInputStream(new FileInputStream("src\\main\\data\\leaderboard.ser"));
             while (reader.read() != -1) {
                 leaderboard.add((PlayerScore) reader.readObject());
             }
             reader.close();
		} catch (ClassNotFoundException e) {
		    e.printStackTrace();
		    return Collections.emptyList();
        } catch (IOException i) {
		    i.printStackTrace();
		    return Collections.emptyList();
		}
		return leaderboard;
	}
}
