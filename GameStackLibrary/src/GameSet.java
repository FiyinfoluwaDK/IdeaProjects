
public class GameSet {

    private String[] games;
    private int numberOfGames;

    public GameSet(int capacity) {
        if(capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0.");
        }
        games = new String[capacity];
        numberOfGames = 0;
        }


    public boolean isEmpty() {
        return numberOfGames == 0;
    }

    public boolean contains(String gameName) {
        for(int counter = 0; counter < numberOfGames; counter++) {
            if(games[counter].equals(gameName)) {
                return true;
            }
        }
        return false;
    }

    public boolean add(String gameName) {

        if (contains(gameName)) {
            throw new IllegalArgumentException("Game is already in the Library.");
        }

        if (numberOfGames == games.length) {
            throw new IllegalArgumentException("GameLibrary is full.");
        }

        games[numberOfGames] = gameName;
        numberOfGames++;

        return true;
    }

    public boolean remove(String gameName) {
        if (!contains(gameName)) {
            throw new IllegalArgumentException("Game is not in the Library.");
        }
        if (numberOfGames == 0) {
            throw new IllegalArgumentException("GameLibrary is empty, can't remove.");
        }

        games[numberOfGames - 1] = gameName;
        numberOfGames--;

        return true;
    }



    public int size() {

        return numberOfGames;
    }
}