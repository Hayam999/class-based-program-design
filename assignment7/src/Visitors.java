interface IArith {
    <R> R accept(<T> t);
}

interface IArithVisitor<R> {
    R apply(<R> r);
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

    public <R> R accept(<T> t) {
        return t.visitConst();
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
    }

    class EvalVisitor implements IArithVisitor<IArith> {
    public IArith apply(IArith obj) {
        obj.accept(this)
    }

    visitConst()
    visitBinaryFormula()
    visitUnaryFormula()
}