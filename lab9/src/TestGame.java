import java.util.*;
import tester.*;
import javalib.impworld.*;
import javalib.worldimages.*;
import java.awt.Color;

class TestGame extends World {

    int TILE_WIDTH = 1500 / 4;
    int TILE_HEIGHT = 1500 / 4;
    int FONT_SIZE = 44;
    int WIDTH = 1500;
    int HEIGHT = 1500;
    int VStep = HEIGHT / 4;
    int HSTEP = WIDTH / 4;
    int col = 0;
    int row = 0;

    public WorldScene makeScene() {

        WorldImage background = new RectangleImage(WIDTH, HEIGHT, OutlineMode.OUTLINE, Color.BLACK);
        // draw Tile Image
        WorldImage finImg = new OverlayImage(new TextImage("5", FONT_SIZE,
                Color.GREEN),
                new RectangleImage(TILE_WIDTH, TILE_HEIGHT, OutlineMode.SOLID, Color.GREEN));

        // add tile image to background

        background = new OverlayOffsetAlign(AlignModeX.LEFT, AlignModeY.TOP, finImg, 0, -VStep, background);
        background = new OverlayOffsetAlign(AlignModeX.LEFT, AlignModeY.TOP, finImg, -HSTEP * 3, 0, background);
        background = new OverlayOffsetAlign(AlignModeX.LEFT, AlignModeY.TOP, finImg, -HSTEP * 2, 0, background);
        background = new OverlayOffsetAlign(AlignModeX.LEFT, AlignModeY.TOP, finImg, -HSTEP, 0, background);
        background = new OverlayOffsetAlign(AlignModeX.LEFT, AlignModeY.TOP, finImg, 0, 0, background);

        WorldScene scene = this.getEmptyScene();
        // WorldImage circle = new CircleImage(400, OutlineMode.SOLID, Color.BLACK);
        // WorldImage circleWrapper = new RectangleImage(800, 800, OutlineMode.OUTLINE,
        // Color.RED);
        // WorldImage f = new OverlayImage(circle, circleWrapper);

        scene.placeImageXY(background.movePinhole(-1 * (WIDTH / 2), -1 * (HEIGHT / 2)), 0, 0);
        return scene;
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