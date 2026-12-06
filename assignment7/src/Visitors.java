import tester.*;

interface IArith {
    <R> R accept(IArithVisitor<R> visitor);
}

interface IArithVisitor<R> {
    R apply();

    // is it right to make the visit return the type R
    R visitConst(Const c);

    R visitUnaryFormula(UnaryFormula uf);

    R visitBinaryFormula(BinaryFormula bif);
}

class Function<T, R> {

}

class BiFunction<T, A1, A2> {

}

class Const implements IArith {
    double num;

    Const(double num) {
        this.num = num;
    }

    public <R> R accept(IArithVisitor<R> visitor) {
        return visitor.visitConst(this);
    }

}

class UnaryFormula implements IArith {
    Function<Double, Double> func;
    String name;
    IArith child;

    UnaryFormula(Function<Double, Double> func, String name, IArith child) {
        this.func = func;
        this.name = name;
        this.child = child;
    }

    public <R> R accept(IArithVisitor<R> visitor) {
        return visitor.visitUnaryFormula(this);
    }

}

class BinaryFormula implements IArith {
    BiFunction<Double, Double, Double> func;
    String name;
    IArith left;
    IArith right;

    BinaryFormula(BiFunction<Double, Double, Double> func, String name, IArith left, IArith right) {
        this.func = func;
        this.name = name;
        this.left = left;
        this.right = right;
    }

    public <R> R accept(IArithVisitor<R> visitor) {
        return visitor.visitBinaryFormula(this);
    }
}

class EvalVisitor implements IArithVisitor<IArith> {
    public IArith apply(IArith obj) {
        obj.accept(this)
    }

    Double visitConst(Const c) {
        return c.num;
    }

    Double visitUnaryFormula(UnaryFormula uf) {
        return uf
    }

    Double visitBinaryFormula(BinaryFormula bif) {
        return bi.func()
    }
}

class ExamplesVisitors {

    boolean testMethod(Tester t) {
        return t.checkExpect(null, null);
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
        Tester.runReport(new ExamplesVisitors(), false, false);
    }

}