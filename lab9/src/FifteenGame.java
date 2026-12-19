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

// // Represents an individual tile
// class Tile {
// // The number on the tile. Use 0 to represent the hole
// int value;

// // Draws this tile onto the background at the specified logical coordinates
// WorldImage drawAt(int col, int row, WorldImage background) {
// }
// }

// class FifteenGame extends World {
// // represents the rows of tiles
// ArrayList<ArrayList<Tile>> tiles;

// // draws the game
// public WorldScene makeScene() {
// }

// // handles keystrokes
// public void onKeyEvent(String k) {
// // needs to handle up, down, left, right to move the hole
// // extra: handle "u" to undo moves

// }
// }

class ExampleFifteenGame {
    ArrayList<Integer> arr1;
    Utils utils;

    void initData() {

        arr1 = new ArrayList<Integer>(Arrays.asList(1, 3, 4, 5, 7, 8));
        utils = new Utils();
    }

    void removeOddFromArr1() {
        this.utils.removeExcept(arr1, new isEven());
    }

    void testRemoveExcept(Tester t) {
        initData();
        removeOddFromArr1();
        t.checkExpect(this.arr1.size(), 2);
    }

    // void testGame(Tester t) {SSSSSS
    // FifteenGame g = new FifteenGame();
    // g.bigBang(120, 120);
    // }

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
        ex.initData();
        ArrayList<Integer> result = ex.arr1;
        System.out.println(result);
        ex.utils.removeExcept(ex.arr1, new isEven());
        System.out.println(ex.arr1);
        // ============================================================

        // NORMAL MODE: runs the full test suite (has the 60ms timeout,
        // fine for a plain run, awkward if you're paused at a breakpoint)
        Tester.runReport(new ExampleFifteenGame(), false, false);
    }
}