import tester.*;

interface IArith {
    <R> R accept(IArithVisitor<R> visitor);
}

interface IArithVisitor<R> {
    R apply(IArith obj);

    // is it right to make the visit return the type R
    R visitConst(Const c);

    R visitUnaryFormula(UnaryFormula uf);

    R visitBinaryFormula(BinaryFormula bif);
}

interface Function<R, A> {
    R apply(A arg);
}

interface BiFunction<R, A1, A2> {
    R apply(A1 arg1, A2 arg2);
}

class Plus implements BiFunction<Double, Double, Double> {

    public Double apply(Double arg1, Double arg2) {
        return arg1 + arg2;
    }
}

class Minus implements BiFunction<Double, Double, Double> {
    public Double apply(Double arg1, Double arg2) {
        return arg1 - arg2;
    }
}

class Mul implements BiFunction<Double, Double, Double> {
    public Double apply(Double arg1, Double arg2) {
        return arg1 * arg2;
    }
}

class Div implements BiFunction<Double, Double, Double> {
    public Double apply(Double arg1, Double arg2) {
        return arg1 / arg2;
    }
}

class Neg implements Function<Double, Double> {
    public Double apply(Double arg) {
        return arg * -1;
    }
}

class Sqr implements Function<Double, Double> {
    public Double apply(Double arg) {
        return arg * arg;
    }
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

class EvalVisitor implements IArithVisitor<Double> {
    public Double apply(IArith obj) {
        return obj.accept(this);
    }

    public Double visitConst(Const c) {
        return c.num;
    }

    public Double visitUnaryFormula(UnaryFormula uf) {
        return uf.func.apply(this.apply(uf.child));
    }

    public Double visitBinaryFormula(BinaryFormula bif) {
        return bif.func.apply(this.apply(bif.left), this.apply(bif.right));
    }
}

class PrintVistor implements IArithVisitor<String> {

    public String apply(IArith obj) {
        return obj.accept(this);
    }

    public String visitConst(Const c) {
        return Double.toString(c.num);
    }

    public String visitUnaryFormula(UnaryFormula uf) {
        return " (" + uf.name + " " + this.apply(uf.child) + ") ";
    }

    public String visitBinaryFormula(BinaryFormula bif) {
        return "(" + bif.name + " " + this.apply(bif.left) + " " + this.apply(bif.right) + " )";

    }
}

class DoublerVisitor implements IArithVisitor<IArith> {
    public IArith apply(IArith obj) {
        return obj.accept(this);
    }

    public IArith visitConst(Const c) {
        return new Const(c.num * 2);
    }

    public IArith visitUnaryFormula(UnaryFormula uf) {
        return new UnaryFormula(uf.func, null, this.apply(uf.child));
    }

    public IArith visitBinaryFormula(BinaryFormula bif) {
        return new BinaryFormula(bif.func, bif.name, this.apply(bif.left), this.apply(bif.right));
    }
}

class NoNegativeResults implements IArithVisitor<Boolean> {
    EvalVisitor Eval = new EvalVisitor();

    public Boolean apply(IArith obj) {
        return obj.accept(this);
    }

    public Boolean visitConst(Const c) {
        return (Eval.apply(c) < 0);
    }

    public Boolean visitUnaryFormula(UnaryFormula uf) {
        return (Eval.apply(uf) < 0);
    }

    public Boolean visitBinaryFormula(BinaryFormula bif) {
        return (Eval.apply(bif) < 0);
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