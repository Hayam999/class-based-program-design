import java.util.*;
import tester.*;
import javalib.impworld.*;
import javalib.worldimages.*;
import java.awt.Color;

interface Predicate<T> {
    Boolean apply(T t);
}

class isEven implements Predicate<Integer> {
    public Boolean apply(Integer num) {
        return num % 2 == 0;
    }
}

// produce a new ArrayList<T> containing all the items of the given list that
// pass the predicate;
class Utils {
    <T> ArrayList<T> filter(ArrayList<T> arr, Predicate<T> pred) {
        ArrayList<T> newArray = new ArrayList<T>();
        for (T item : arr) {
            if (pred.apply(item)) {
                newArray.add(item);
            }
        }
        return newArray;
    }

    <T> void removeExcept(ArrayList<T> arr, Predicate<T> pred) {
        ArrayList<T> newArray = this.filter(arr, pred);
        int oldArrSize = arr.size();
        int indexOfElementToRemove = newArray.size();

        for (int i = 0; i < oldArrSize; i++) {
            if (i < newArray.size()) {
                arr.set(i, newArray.get(i));
            }

            else {
                arr.remove(indexOfElementToRemove);
            }
        }
    }

}

// Represents an individual tile
class Tile {
    // The number on the tile. Use 0 to represent the hole
    int value;
    int TILE_WIDTH = 1500 / 4;
    int TILE_HEIGHT = 1500 / 4;
    int FONT_SIZE = 100;

    Tile(int value) {
        this.value = value;
    }

    // Draws this tile onto the background at the specified logical coordinates
    WorldImage drawAt(int col, int row, WorldImage background) {
        WorldImage finImg = this.drawTileSquare(this.value);

        return new OverlayOffsetAlign(AlignModeX.LEFT, AlignModeY.TOP, finImg, col, row, background);

    }

    private WorldImage drawTileSquare(int value) {
        String strVal;
        if (value == 0) {
            strVal = " ";
        } else {
            strVal = Integer.toString(value);
        }
        return new OverlayImage(new TextImage(strVal, FONT_SIZE, Color.GREEN),
                new RectangleImage(TILE_WIDTH, TILE_HEIGHT, OutlineMode.OUTLINE, Color.BLACK));

    }

    public boolean same(Tile t) {
        return this.value == t.value;
    }

}

class FifteenGame extends World {
    // represents the rows of tiles
    ArrayList<ArrayList<Tile>> tiles;
    ArrayList<ArrayList<Tile>> shuffledTiles;
    int COL = 4;
    int ROW = 4;
    int WIDTH = 1500;
    int HEIGHT = 1500;
    int STEP = WIDTH / ROW;
    Random rand = new Random();
    int FONT_SIZE = 100;
    ArrayList<String> movesHistory;
    Posn currentEmpyTilePos;

    FifteenGame() {
        this.tiles = new ArrayList<ArrayList<Tile>>();
        this.shuffledTiles = new ArrayList<ArrayList<Tile>>();
        this.movesHistory = new ArrayList<String>();
        int i = 0;
        for (int r = 0; r < ROW; r++) {
            ArrayList<Tile> row = new ArrayList<Tile>();
            for (int c = 0; c < COL; c++) {
                row.add(new Tile(i));
                i++;
            }
            this.tiles.add(row);
        }

        ArrayList<Integer> prevNums = new ArrayList<Integer>();

        for (int r = 0; r < ROW; r++) {
            ArrayList<Tile> shuffledRow = new ArrayList<Tile>();
            for (int c = 0; c < COL; c++) {
                int randVal = this.generateRand(prevNums);
                prevNums.add(randVal);
                shuffledRow.add(new Tile(randVal));
                if (randVal == 0) {
                    this.currentEmpyTilePos = new Posn(c, r);
                }
            }
            this.shuffledTiles.add(shuffledRow);
        }

        this.currentEmpyTilePos = this.calcEmptyTilePos();
    }

    FifteenGame(ArrayList<ArrayList<Tile>> tiles, ArrayList<ArrayList<Tile>> shuffledTiles) {
        this.tiles = tiles;
        this.shuffledTiles = shuffledTiles;
        this.movesHistory = new ArrayList<String>();
        this.currentEmpyTilePos = this.calcEmptyTilePos();

    }

    public Posn calcEmptyTilePos() {
        Posn tilePos = new Posn(0, 0);
        for (int r = 0; r < ROW; r++) {
            for (int c = 0; c < COL; c++) {
                if (this.shuffledTiles.get(r).get(c).value == 0) {
                    tilePos = new Posn(c, r);
                }
            }
        }
        return tilePos;
    }

    public Posn getEmptyTilePos() {
        return this.currentEmpyTilePos;
    }

    // draws the game
    public WorldScene makeScene() {

        WorldImage background = new RectangleImage(WIDTH, HEIGHT, OutlineMode.OUTLINE, Color.BLACK);

        for (int r = 0; r < ROW; r++) {

            for (int c = 0; c < COL; c++) {
                background = this.shuffledTiles.get(r).get(c).drawAt(-1 * STEP * c, -1 * STEP * r, background);
            }
        }

        WorldScene scene = this.getEmptyScene();

        scene.placeImageXY(background.movePinhole(-1 * (WIDTH / 2), -1 * (HEIGHT / 2)), 0, 0);

        return scene;
    }

    // handles keystrokes
    public void onKeyEvent(String k) {
        // needs to handle up, down, left, right to move the hole
        // extra: handle "u" to undo moves

        // TODO discover why pressing the keys do not case any change in the game state

        if (this.possibleMove(k)) {
            if (k.equals("up")) {
                this.moveUp();
            } else if (k.equals("down")) {
                this.moveDown();
            } else if (k.equals("left")) {
                this.moveLeft();
            } else if (k.equals("right")) {
                this.moveRight();
            } else if (k.equals("u")) {
                this.undoMove();
            }
            updateMovesHistory(k);
        }
    }

    public void moveUp() {
        int row = this.currentEmpyTilePos.y;
        int col = this.currentEmpyTilePos.x;

        Tile mtTile = this.shuffledTiles.get(row).get(col);
        Tile upperTile = this.shuffledTiles.get(row - 1).get(col);
        this.shuffledTiles.get(row - 1).set(col, mtTile);
        this.shuffledTiles.get(row).set(col, upperTile);
        updateCurrnetEmptyTilePos(col, row - 1);
    }

    public void moveDown() {

        int row = this.currentEmpyTilePos.y;
        int col = this.currentEmpyTilePos.x;

        Tile mtTile = this.shuffledTiles.get(row).get(col);
        Tile downTile = this.shuffledTiles.get(row + 1).get(col);
        this.shuffledTiles.get(row + 1).set(col, mtTile);
        this.shuffledTiles.get(row).set(col, downTile);
        updateCurrnetEmptyTilePos(col, row + 1);
    }

    public void moveLeft() {

        int row = this.currentEmpyTilePos.y;
        int col = this.currentEmpyTilePos.x;

        Tile mtTile = this.shuffledTiles.get(row).get(col);
        Tile leftTile = this.shuffledTiles.get(row).get(col - 1);
        this.shuffledTiles.get(row).set(col - 1, mtTile);
        this.shuffledTiles.get(row).set(col, leftTile);
        updateCurrnetEmptyTilePos(col - 1, row);
    }

    public void moveRight() {

        int row = this.currentEmpyTilePos.y;
        int col = this.currentEmpyTilePos.x;

        Tile mtTile = this.shuffledTiles.get(row).get(col);
        Tile rightTile = this.shuffledTiles.get(row).get(col + 1);
        this.shuffledTiles.get(row).set(col + 1, mtTile);
        this.shuffledTiles.get(row).set(col, rightTile);
        updateCurrnetEmptyTilePos(col + 1, row);
    }

    public void undoMove() {
        String prevMove = this.movesHistory.get(this.movesHistory.size() - 1);

        if (prevMove.equals("up")) {
            this.moveDown();
        } else if (prevMove.equals("down")) {
            this.moveUp();
        } else if (prevMove.equals("left")) {
            this.moveRight();
        } else if (prevMove.equals("right")) {
            this.moveLeft();
        }
    }

    public void updateCurrnetEmptyTilePos(int x, int y) {
        this.currentEmpyTilePos = new Posn(x, y);
    }

    public void updateMovesHistory(String move) {
        if (move.equals("u")) {

            this.movesHistory.remove(this.movesHistory.size() - 1);
        } else {
            if (move.equals("up") || move.equals("down") || move.equals("left") || move.equals("right")) {
                this.movesHistory.add(move);
            }
        }
    }

    public boolean possibleMove(String move) {
        // x = index of the inner array, y = index of the outer array;
        // assuming left will make the tile move to the left of the screen;

        if (move.equals("up")) {

            if (currentEmpyTilePos.y <= 0) {
                return false;
            } else
                return true;
        } else if (move.equals("down")) {
            if (currentEmpyTilePos.y >= ROW - 1) {
                return false;
            } else {
                return true;
            }
        } else if (move.equals("left")) {
            if (currentEmpyTilePos.x <= 0) {
                return false;
            } else {
                return true;
            }
        } else if (move.equals("right")) {
            if (currentEmpyTilePos.x >= COL - 1) {
                return false;
            } else
                return true;

        } else if (move.equals("u")) {
            if (this.movesHistory.size() <= 0) {
                return false;
            }
            return true;

        } else {
            return true;
        }
    }

    // Generates a random number between 0 and ROW that does not exist in arr;
    private int generateRand(ArrayList<Integer> arr) {
        int tileNumbers = ROW * COL;
        int randNum = this.rand.nextInt(tileNumbers);
        while (arr.contains(randNum)) {
            randNum = this.rand.nextInt(tileNumbers);
        }
        return randNum;
    }

    // check if the tiles in this.shuffledTiles has the same order as
    // this.tiles
    // NOTE this method is what the world ends at

    public boolean shuffledTilesSameAsTile() {
        boolean allTrue = true;
        for (int r = 0; r < ROW; r++) {
            for (int c = 0; c < COL; c++) {
                allTrue = allTrue && (this.tiles.get(r).get(c).same(this.shuffledTiles.get(r).get(c)));

            }
        }
        return allTrue;
    }

    public WorldScene lastScene(String msg) {

        WorldScene scene = this.getEmptyScene();
        WorldImage finalScene = new OverlayImage(
                new RectangleImage(WIDTH, HEIGHT, OutlineMode.OUTLINE, Color.GREEN),
                new TextImage(msg, FONT_SIZE * 4, Color.BLUE));
        scene.placeImageXY(finalScene.movePinhole(-1 * (WIDTH / 2), -1 * (HEIGHT / 2)), 0, 0);
        return scene;
    }
}

class ExampleFifteenGame {
    ArrayList<Integer> arr1;
    Utils utils;
    FifteenGame winnerState;
    FifteenGame playingState;

    void initData() {

        arr1 = new ArrayList<Integer>(Arrays.asList(1, 3, 4, 5, 7, 8));
        utils = new Utils();

        ArrayList<ArrayList<Tile>> tiles = new ArrayList<ArrayList<Tile>>(Arrays.asList(
                new ArrayList<Tile>(Arrays.asList(new Tile(0), new Tile(1),
                        new Tile(2), new Tile(3))),
                new ArrayList<Tile>(Arrays.asList(new Tile(4), new Tile(5),
                        new Tile(6), new Tile(7))),
                new ArrayList<Tile>(Arrays.asList(new Tile(8), new Tile(9),
                        new Tile(10), new Tile(11))),
                new ArrayList<Tile>(Arrays.asList(new Tile(12), new Tile(13),
                        new Tile(14), new Tile(15)))));

        ArrayList<ArrayList<Tile>> shuffledtiles = new ArrayList<ArrayList<Tile>>(Arrays.asList(
                new ArrayList<Tile>(Arrays.asList(new Tile(9), new Tile(2),
                        new Tile(1), new Tile(3))),
                new ArrayList<Tile>(Arrays.asList(new Tile(7), new Tile(5),
                        new Tile(6), new Tile(4))),
                new ArrayList<Tile>(Arrays.asList(new Tile(8), new Tile(0),
                        new Tile(10), new Tile(11))),
                new ArrayList<Tile>(Arrays.asList(new Tile(15), new Tile(13),
                        new Tile(14), new Tile(12)))));

        winnerState = new FifteenGame(tiles, tiles);
        playingState = new FifteenGame(tiles, shuffledtiles);
    }

    void removeOddFromArr1() {
        this.utils.removeExcept(arr1, new isEven());
    }

    void testRemoveExcept(Tester t) {
        initData();
        removeOddFromArr1();
        t.checkExpect(this.arr1.size(), 2);
    }

    void testShuffledTilesSameAsTile(Tester t) {
        initData();
        t.checkExpect(this.winnerState.shuffledTilesSameAsTile(), true);
        t.checkExpect(this.playingState.shuffledTilesSameAsTile(), false);
    }

    void testMtTilePos(Tester t) {
        initData();
        t.checkExpect(winnerState.getEmptyTilePos(), new Posn(0, 0));
        t.checkExpect(playingState.getEmptyTilePos(), new Posn(1, 2));
    }

    void testGame(Tester t) {
        FifteenGame g = new FifteenGame();
        g.bigBang(1500, 1500);
    }

    public static void main(String[] args) {

        // ============================================================
        // DEBUG MODE: use this when you want to set a breakpoint and
        // step through a specific method. Tester.runReport is NOT used
        // here, so there's no 60ms watchdog timeout to fight with the
        // debugger -- you can pause for as long as you want.
        //
        // To use it: comment out the "NORMAL MODE" line below, uncomment
        // this block, edit the method call to whatever you're currently
        // debugging, put your breakpoint inside that method, then hit
        // Debug (F5) on this file/config.
        // ------------------------------------------------------------
        ExampleFifteenGame ex = new ExampleFifteenGame();

        ex.testGame(new Tester());

        // ============================================================

        // NORMAL MODE: runs the full test suite (has the 60ms timeout,
        // fine for a plain run, awkward if you're paused at a breakpoint)
        // Tester.runReport(new ExampleFifteenGame(), false, false);
    }
}