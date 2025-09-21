package no.uib.inf101.wordfeud.model.Tile;

import java.util.*;

public class TileBag implements TileFactory {

    private final List<Tile> tiles;

    public TileBag() {
        this(new Random());
    }

    public TileBag(Random random) {
        this.tiles = new ArrayList<>();
        initializeBag();
        Collections.shuffle(tiles, random);
    }

    private void initializeBag() {
        Map<String, Integer> letterFrequencies = Map.ofEntries(
            Map.entry("A", 10), Map.entry("B", 2), Map.entry("C", 2), Map.entry("D", 5),
            Map.entry("E", 12), Map.entry("F", 2), Map.entry("G", 3), Map.entry("H", 3),
            Map.entry("I", 9), Map.entry("J", 1), Map.entry("K", 1), Map.entry("L", 4),
            Map.entry("M", 2), Map.entry("N", 6), Map.entry("O", 7), Map.entry("P", 2),
            Map.entry("Q", 1), Map.entry("R", 6), Map.entry("S", 5), Map.entry("T", 7),
            Map.entry("U", 4), Map.entry("V", 2), Map.entry("W", 2), Map.entry("X", 1),
            Map.entry("Y", 2), Map.entry("Z", 1)
        );

        for (Map.Entry<String, Integer> entry : letterFrequencies.entrySet()) {
            for (int i = 0; i < entry.getValue(); i++) {
                tiles.add(Tile.newTile(entry.getKey()));
            }
        }
    }

    @Override
    public Tile getNext() {
        if (tiles.isEmpty()) {
            throw new IllegalStateException("The tile bag is empty.");
        }
        return tiles.remove(tiles.size() - 1);
    }

    @Override
    public boolean isEmpty() {
        return tiles.isEmpty();
    }

    @Override
    public int remainingTiles() {
        return tiles.size();
    }
}
