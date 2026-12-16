public class GameMap {

    private String[][] games;
    private int numberOfGames;

    public GameMap(int capacity) {

        if (capacity <= 0) {
            throw new IllegalArgumentException(
                    "Capacity must be greater than 0."
            );
        }

        games = new String[capacity][2];
        numberOfGames = 0;
    }

    public boolean isEmpty() {
        return numberOfGames == 0;
    }

    public boolean contains(String gameName) {

        for (int counter = 0; counter < numberOfGames; counter++) {

            if (games[counter][0].equals(gameName)) {
                return true;
            }
        }

        return false;
    }

    public boolean add(String gameName, String genreName) {

        if (contains(gameName)) {
            throw new IllegalArgumentException(
                    "Game is already in the Library."
            );
        }

        if (numberOfGames == games.length) {
            throw new IllegalArgumentException(
                    "GameLibrary is full."
            );
        }

        games[numberOfGames][0] = gameName;
        games[numberOfGames][1] = genreName;

        numberOfGames++;

        return true;
    }

    public String getGenre(String gameName) {

        for (int counter = 0; counter < numberOfGames; counter++) {

            if (games[counter][0].equals(gameName)) {
                return games[counter][1];
            }
        }

        throw new IllegalArgumentException(
                "Game is not in the Library."
        );
    }

    public boolean remove(String gameName) {

        if (!contains(gameName)) {
            throw new IllegalArgumentException(
                    "Game is not in the Library."
            );
        }

        for (int counter = 0; counter < numberOfGames; counter++) {

            if (games[counter][0].equals(gameName)) {

                for (int index = counter; index < numberOfGames - 1; index++) {

                    games[index][0] = games[index + 1][0];
                    games[index][1] = games[index + 1][1];
                }

                games[numberOfGames - 1][0] = null;
                games[numberOfGames - 1][1] = null;

                numberOfGames--;

                return true;
            }
        }

        return false;
    }

    public int size() {
        return numberOfGames;
    }
}