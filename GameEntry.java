
// This class represents a game entry with a name and score.
public class GameEntry {
    // this variable holds the name of the player or team.
    private String name;
    // this variable holds the score associated with the entry.
    private int score;

    // Constructor to initialize a GameEntry with a name and score.
    public GameEntry(String name, int score) {
        this.name = name;
        this.score = score;
    }

    // methiod to get the name of the GameEntry.
    public String getName() {
        return name;
    }

    // method to get the score of the GameEntry.
    public int getScore() {
        return score;
    }

    // method to return a string representation of the GameEntry.
    @Override
    public String toString() {
        return name + " : " + score;
    }
}
