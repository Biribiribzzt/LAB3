

public class MyScoreboardTest {
    public static void main(String[] args) {
        MyScoreboard scoreboard = new MyScoreboard();


        int numberOfEntries = 5; 


        for (int i = 0; i <= numberOfEntries; i++) {
            String name = "Player" + (i + 1);
            int score = (int) (Math.random() * 300);            
            scoreboard.addEntry(name, score,true);
        }
        System.out.println("Scoreboard Entries:");


        scoreboard.printEntries();
        System.out.println("Entry at index 1: " + 
        scoreboard.getEntry(1));


        scoreboard.removeEntry(0);
        System.out.println("After removing entry at index 0:");


        scoreboard.printEntries();
        System.out.println("Size of scoreboard: " + scoreboard.size());
    }
}

