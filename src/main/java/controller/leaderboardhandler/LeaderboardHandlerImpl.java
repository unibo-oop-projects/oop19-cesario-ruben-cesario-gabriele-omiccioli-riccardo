package controller.leaderboardhandler;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collections;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;

import model.ship.PlayerShip.PlayerScore;

public final class LeaderboardHandlerImpl implements LeaderboardHandler {

    private static final int SIZE = 10;
    private static final String FILE_NAME = "src/main/data/leaderboard.ser";

    /**
     * {@inheritDoc}
     */
    @Override
    public void save(final PlayerScore score) {
        final List<PlayerScore> leaderboard = getLeaderboard();
        if (oneOfBest(leaderboard, score)) {
            leaderboard.add(score);
            sort(leaderboard);
            try (ObjectOutputStream writer = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
                writer.writeInt(leaderboard.size());
                 for (final PlayerScore leaderboardScore : leaderboard) {
                     System.out.println("SCRIVO");
                     writer.writeObject(leaderboardScore);
                 }
              } catch (IOException i) {
                  i.printStackTrace();
              }
        }
        System.out.println("FINITO");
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
        try (ObjectInputStream reader = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            final Integer saved = reader.readInt();
            for (int i = 0; i < saved; i++) {
                System.out.println("LEGGO");
                final PlayerScore score = ((PlayerScore) reader.readObject());
                System.out.println(score.getTotalScore());
                leaderboard.add(score);
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IOException i) {
            return new ArrayList<PlayerScore>();
        } 
        System.out.println(leaderboard);
        return leaderboard;
    }
}
