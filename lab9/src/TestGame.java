import java.util.*;
import tester.*;
import javalib.impworld.*;
import javalib.worldimages.*;
import java.awt.Color;

class Tile {
    // The number on the tile. Use 0 to represent the hole
    int value;
    int TILE_WIDTH = 1500 / 4;
    int TILE_HEIGHT = 1500 / 4;
    int FONT_SIZE = 22;

    Tile(int value) {
        this.value = value;
    }

    // Draws this tile onto the background at the specified logical coordinates
    WorldImage drawAt(int col, int row, WorldImage background) {
        WorldImage finImg = this.drawTileSquare(this.value);

        return new OverlayOffsetAlign(AlignModeX.LEFT, AlignModeY.TOP, finImg, col, row, background);

    }

    private WorldImage drawTileSquare(int value) {
        return new OverlayImage(new TextImage(Integer.toString(value), FONT_SIZE, Color.GREEN),
                new RectangleImage(TILE_WIDTH, TILE_HEIGHT, OutlineMode.OUTLINE, Color.BLACK));

    }
}

class TestGame extends World {

    ArrayList<ArrayList<Tile>> tiles;
    int TILE_WIDTH = 1500 / 4;
    int TILE_HEIGHT = 1500 / 4;
    int FONT_SIZE = 44;
    int WIDTH = 1500;
    int HEIGHT = 1500;
    int STEP = HEIGHT / 4;
    int COL = 4;
    int ROW = 4;

    Random rand = new Random();

    TestGame() {
        this.tiles = new ArrayList<ArrayList<Tile>>();
        int i = 0;
        for (int c = 0; c < COL; c++) {
            ArrayList<Tile> row = new ArrayList<Tile>();
            for (int r = 0; r < ROW; r++) {
                row.add(new Tile(i));
                i++;
            }
            this.tiles.add(row);
        }
    }

    public WorldScene makeScene() {

        WorldImage background = new RectangleImage(WIDTH, HEIGHT, OutlineMode.OUTLINE, Color.BLACK);
        // draw Tile Image
        ArrayList<Integer> randColArr = new ArrayList<Integer>();
        ArrayList<Integer> randRowArr = new ArrayList<Integer>();

        // add tile image to background
        for (int r = 0; r < ROW; r++) {
            int randRow = this.generateRand(randRowArr);
            randRowArr.add(randRow);

            for (int c = 0; c < COL; c++) {
                int randCol = this.generateRand(randColArr);
                randColArr.add(randCol);
                background = this.tiles.get(randCol).get(randRow).drawAt(-1 * STEP * c, -1 * STEP * r, background);
            }
        }

        WorldScene scene = this.getEmptyScene();
        // WorldImage circle = new CircleImage(400, OutlineMode.SOLID, Color.BLACK);
        // WorldImage circleWrapper = new RectangleImage(800, 800, OutlineMode.OUTLINE,
        // Color.RED);
        // WorldImage f = new OverlayImage(circle, circleWrapper);

        scene.placeImageXY(background.movePinhole(-1 * (WIDTH / 2), -1 * (HEIGHT / 2)), 0, 0);
        return scene;
    }

    private int generateRand(ArrayList<Integer> arr) {
        if (arr.size() == 0) {
            return 0;
        } else {

            return arr.get(arr.size() - 1) + 1;
        }
    }
}

class ExampleTestGame {

    void testGame(Tester t) {
        TestGame g = new TestGame();
        g.bigBang(2000, 2000);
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
        ExampleTestGame ex = new ExampleTestGame();
        ex.testGame(new Tester());

        // ============================================================

        // NORMAL MODE: runs the full test suite (has the 60ms timeout,
        // fine for a plain run, awkward if you're paused at a breakpoint)
        // Tester.runReport(new ExampleFifteenGame(), false, false);
    }
}