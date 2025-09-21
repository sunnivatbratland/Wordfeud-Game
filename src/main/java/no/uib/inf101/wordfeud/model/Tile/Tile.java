package no.uib.inf101.wordfeud.model.Tile;


public class Tile {

    private final String letter;
    private final int score;


    private Tile(String letter, int score){
        this.letter = letter;
        this.score = score;
    }

    /**
     * Returns the letter on this tile.
     *
     * @return the tile's letter
     */
    public String getLetter(){
        return letter;
    }

    /**
     * Returns the point value of this tile's letter.
     *
     * @return the score of the tile
     */
    public int getLetterPoints(){
        return score;
    }
    
    /**
     * Creates a new tile based on the given letter.
     * The letter is case-insensitive and will be converted to uppercase.
     * Throws exception if the letter is invalid.
     *
     * @param letter the letter for the tile
     * @return a new Tile object representing the letter and its score
     */

    public static Tile newTile(String letter) {
        letter = letter.toUpperCase();  
        int points;
    
        switch (letter) {
            case "A": case "E": case "I": case "L": case "N": case "O": case "R": case "S": case "T":
                points = 1; break;
            case "D": case "U":
                points = 2; break;
            case "G": case "M":
                points = 3; break;
            case "B": case "C": case "F": case "H": case "P": case "V": case "W": case "Y":
                points = 4; break;
            case "K":
                points = 5; break;
            case "X":
                points = 8; break;
            case "J": case "Q": case "Z":
                points = 10; break;
            default:
                throw new IllegalArgumentException("Invalid tile letter: " + letter);
        }
    
        return new Tile(letter, points);
    }
}

