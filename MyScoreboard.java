public class MyScoreboard {
    private MyList<GameEntry> entries;

    public MyScoreboard() {
        entries = new MyLinkedList<>();
    }
    public void sortEntries() {
        int size = entries.size();
        GameEntry[] decending = new GameEntry[size];
        for (int i = 0; i < size; i++) {
            decending[i] = entries.get(i);
        }
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (decending[j].getScore() < decending[j + 1].getScore()) {
                    GameEntry temp = decending[j];
                    decending[j] = decending[j + 1];
                    decending[j + 1] = temp;
                }
            }
        }
        entries.clear();
        for (GameEntry entry : decending) {
            entries.add(entry);
        }
    }

    public void addEntry(String name, int score,boolean sort) {
        // Create a new GameEntry and add it to the list also sort by score
        // (assuming higher scores are better)
        GameEntry entry = new GameEntry(name, score);
        entries.add(entry);
        if (sort) {
            sortEntries();
        }
    }

    public GameEntry getEntry(int index) {
        return entries.get(index);
    }

    public void removeEntry(int index) {
        entries.remove(index);
    }

    public int size() {
        return entries.size();
    }

    public void printEntries() {
        for (int i = 0; i < size(); i++) {
            System.out.println(entries.get(i));
        }
    }
}