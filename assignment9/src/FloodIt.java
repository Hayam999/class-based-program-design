import java.util.ArrayList;
import tester.*;
import javalib.impworld.*;
import java.awt.Color;
import javalib.worldimages.*;

// Represents a single square of the game area
class Cell {
    // In logical coordinates, with the origin at the top-left corner of the screen
    int x;
    int y;
    Color color;
    boolean flooded;
    // the four adjacent cells to this one
    Cell left;
    Cell top;
    Cell right;
    Cell bottom;
}

class FloodItWorld extends World {
    // All the cells of the game
    ArrayList<Cell> board;

    public WorldScene makeScene() {

        WorldScene scene = this.getEmptyScene();

        // scene.placeImageXY(image, 0, 0);

        return scene;
    }
}

class ExampleFloodIt {

    void testGame(Tester t) {
        FloodItWorld g = new FloodItWorld();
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
        ExampleFloodIt ex = new ExampleFloodIt();

        ex.testGame(new Tester());

        // ============================================================

        // NORMAL MODE: runs the full test suite (has the 60ms timeout,
        // fine for a plain run, awkward if you're paused at a breakpoint)
        // Tester.runReport(new ExampleFifteenGame(), false, false);
    }
}