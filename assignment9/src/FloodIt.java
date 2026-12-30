import java.util.ArrayList;
import tester.*;
import javalib.impworld.*;
import java.awt.Color;
import javalib.worldimages.*;
import java.util.Arrays;
import java.util.Random;

// Represents a single square of the game area
class Cell {
    // In logical coordinates, with the origin at the top-left corner of the screen
    int x;
    int y;
    int index;
    Color color;
    boolean flooded;
    // the four adjacent cells to this one
    Cell left;
    Cell top;
    Cell right;
    Cell bottom;
    int topBoundry;
    int bottomBoundry;
    int leftBoundry;
    int rightBoundry;

    static int WIDTH = 100;
    static int HEIGHT = 100;

    Cell(int index, Posn pos, Color color) {
        this.x = pos.x;
        this.y = pos.y;
        this.index = index;
        this.top = null;
        this.bottom = null;
        this.left = null;
        this.right = null;
        this.color = color;
        this.flooded = false;
        this.leftBoundry = x * WIDTH;
        this.rightBoundry = (x + 1) * WIDTH;
        this.topBoundry = y * HEIGHT;
        this.bottomBoundry = (y + 1) * HEIGHT;

    }

    public void updateAroundCells(Cell top, Cell bottom, Cell left, Cell right) {
        this.top = top;
        this.bottom = bottom;
        this.left = left;
        this.right = right;
    }

    public boolean insideTheCell(int x, int y) {
        return (x >= this.leftBoundry && x <= this.rightBoundry && y >= this.topBoundry && y <= this.bottomBoundry);
    }

    WorldImage drawAt(WorldImage background) {
        WorldImage finImg = this.drawTileSquare(this.index);

        return new OverlayOffsetAlign(AlignModeX.LEFT, AlignModeY.TOP, finImg, this.x * WIDTH * -1,
                this.y * HEIGHT * -1, background);

    }

    private WorldImage drawTileSquare(int value) {

        return new RectangleImage(Cell.WIDTH, Cell.HEIGHT, OutlineMode.SOLID, this.color);

    }
}

class FloodItWorld extends World {
    // All the cells of the game
    ArrayList<Cell> board;
    ArrayList<Integer> floodedArea;
    // Defines an int constant
    static int ROW = 15;
    static int COL = 15;
    static int BOARD_SIZE = FloodItWorld.ROW * FloodItWorld.COL;

    // STEP is a constant wich represent the width of the cell square;
    static int STEP = 100;
    static int WIDTH = STEP * COL;
    static int HEIGHT = STEP * ROW;

    Random rand = new Random();

    FloodItWorld() {
        this.board = new ArrayList<Cell>();
        this.floodedArea = new ArrayList<Integer>();
        ArrayList<Color> colors = new ArrayList<Color>(Arrays.asList(Color.RED, Color.GREEN,
                Color.CYAN, Color.LIGHT_GRAY, Color.BLUE, Color.BLACK, Color.MAGENTA, Color.ORANGE,
                Color.PINK, Color.YELLOW));

        int i = 0;
        int colorIndexBoundry = colors.size();
        for (int r = 0; r < FloodItWorld.ROW; r++) {

            for (int c = 0; c < FloodItWorld.COL; c++) {
                int randColorIndex = rand.nextInt(colorIndexBoundry);
                this.board.add(new Cell(i, new Posn(c, r), colors.get(randColorIndex)));
                i++;
            }
        }

        // overrding the top, bottom, left, right of each cell in the board;
        for (int n = 0; n < FloodItWorld.BOARD_SIZE; n++) {

            Cell top;
            Cell bottom;
            Cell right;
            Cell left;
            Cell oldCell = this.board.get(n);

            // defining top conditionally
            if (n < FloodItWorld.COL) {
                top = null;
            } else {
                top = this.board.get(n - FloodItWorld.COL);
            }

            // defining bottom conditionally
            if (n + FloodItWorld.COL >= FloodItWorld.BOARD_SIZE) {
                bottom = null;
            } else {
                bottom = this.board.get(n + FloodItWorld.COL);
            }

            // defining right conditionally
            if ((n + 1 % FloodItWorld.COL == 0) || (n + 1 == FloodItWorld.BOARD_SIZE)) {
                right = null;
            } else {
                right = this.board.get(n + 1);
            }

            // defining left conditionally
            if (n % FloodItWorld.COL == 0) {
                left = null;
            } else {
                left = this.board.get(n - 1);
            }

            oldCell.updateAroundCells(top, bottom, left, right);
        }
    }

    public WorldScene makeScene() {

        WorldImage background = new RectangleImage(FloodItWorld.WIDTH, FloodItWorld.HEIGHT,
                OutlineMode.OUTLINE, Color.BLACK);

        for (int i = 0; i < FloodItWorld.BOARD_SIZE; i++) {
            background = this.board.get(i).drawAt(background);
        }
        WorldScene scene = this.getEmptyScene();

        scene.placeImageXY(background.movePinhole(-1 * (WIDTH / 2), -1 * (HEIGHT / 2)), 0, 0);

        return scene;
    }

    @Override
    public void onMouseClicked(Posn mouse) {

        System.out.println(Integer.toString(this.getClickedCell(mouse.x, mouse.y)));
    }

    public int getClickedCell(int x, int y) {
        int result = 0;
        System.out.println("Insed getClickedCell");
        for (Cell cell : this.board) {
            if (cell.insideTheCell(x, y)) {
                System.out.println("got the clicked cell");
                result = cell.index;
            }

        }
        return result;
    }

    public Cell getCell(int index) {
        return this.board.get(index);
    }
}

class ExampleFloodIt {
    FloodItWorld game;
    Cell upperCell;
    Cell middleCell;

    void initData() {
        game = new FloodItWorld();
        upperCell = game.getCell(0);
    }

    void testInsideTheCell(Tester t) {
        initData();
        t.checkExpect(upperCell.insideTheCell(0, 0), true);
        t.checkExpect(upperCell.insideTheCell(10, 20), true);
        t.checkExpect(upperCell.insideTheCell(200, 200), false);

    }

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
        // Tester.runReport(new ExampleFloodIt(), false, false);
    }
}