import java.util.ArrayList;
import tester.*;
import javalib.impworld.*;
import javalib.worldimages.*;
import java.awt.Color;

interface Predicate<T> {
    Boolean apply(T t);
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
        // This method is harder
    }

}

// Represents an individual tile
class Tile {
    // The number on the tile. Use 0 to represent the hole
    int value;

    // Draws this tile onto the background at the specified logical coordinates
    WorldImage drawAt(int col, int row, WorldImage background) {
    }
}

class FifteenGame extends World {
    // represents the rows of tiles
    ArrayList<ArrayList<Tile>> tiles;

    // draws the game
    public WorldScene makeScene() {
    }

    // handles keystrokes
    public void onKeyEvent(String k) {
        // needs to handle up, down, left, right to move the hole
        // extra: handle "u" to undo moves

    }
}

class ExampleFifteenGame {
    void testGame(Tester t) {
        FifteenGame g = new FifteenGame();
        g.bigBang(120, 120);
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
        // Examples nums = new Examples();
        // boolean result = nums.satisfyingStrict.strictSatisfy();
        // System.out.println(result);
        // ============================================================

        // NORMAL MODE: runs the full test suite (has the 60ms timeout,
        // fine for a plain run, awkward if you're paused at a breakpoint)
        Tester.runReport(new Examples(), false, false);
    }
}