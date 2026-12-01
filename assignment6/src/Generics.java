import java.util.*;
import tester.*;
interface IFunc<A, R> {
  R apply(A input);
}

interface IFunc2<A1, A2, R> {
    R apply(A1 arg1, A2 arg2);
}
 

interface IPred<T> {
  boolean apply(T t);
}

// generic list
interface IList<T> {
  // map over a list, and produce a new list with a (possibly different)
  // element type
  <U> IList<U> map(IFunc<T, U> f);
  <R> R foldr(IFunc2<T, R, R> func, R base);
  <U> U findSolutionOrElse(IFunc<T, U> convert, IPred<U> pred, U backup);

}

interface IABST<T> {
    IABST<T> insert(T t);
    boolean present(T t);
    T leftMost();
    boolean youLeaf();
    IABST<T> getRight();
    IABST<T> getRightHelper(T leftMostItem);
    boolean sameTree(IABST<T> givenTree);
    boolean sameData(IABST<T> givenTree);
    T getData();
    IABST<T> getRightField();
    IABST<T> getLeftField();
    IList<T> buildList();
  
}

abstract class ABST<T> implements IABST<T>{
   Comparator<T> order;
   

   ABST (Comparator<T> order) {
    this.order = order;
   }

}

class Leaf<T> extends ABST<T> {

    Leaf(Comparator<T> order) {
        super(order);
    }

   
    public  IABST<T> insert(T t) {
        return new Node<T>(this.order, t, this, this);
    }

    public boolean present(T t) {
        return false;
    }
    
    public T leftMost() {
        throw new RuntimeException("No leftmost item of an empty tree");
    }

    public boolean youLeaf() {
        return true;
    }

    public IABST<T> getRight() {
        throw new RuntimeException("No right of an empty tree");
    }

    public IABST<T> getRightHelper(T leftMostItem) {
        return new Leaf<T>(this.order);
    }

    public boolean sameTree(IABST<T> givenTree) {
        if (givenTree.youLeaf()) {
            return true;
        }
        else {
            return false;
        }
    }

    public boolean sameData(IABST<T> givenTree) {
        return true;
    }

    public T getData() {
        throw new RuntimeException("No data of an empty tree");
    }

    public IABST<T> getRightField() {
        throw new RuntimeException("No right of an empty tree");
    }

    public IABST<T> getLeftField() {
        throw new RuntimeException("No left of an empty tree");
    }

    public IList<T> buildList() {
        return new MtList<T>();
    }
}

class Node<T> extends ABST<T> {
    T data;
    IABST<T> left;
    IABST<T> right;
    
    Node(Comparator<T> order, T data, IABST<T> left, IABST<T> right) {
        super(order);
        this.data = data;
        this.left = left;
        this.right = right;
    }

    public T getData() {
        return this.data;
    }
  

    public IABST<T> getRightField() {
        return this.right;
    }

    public IABST<T> getLeftField() {
        return this.left;
    }
    public IABST<T> insert(T t) {
        int diff = this.order.compare(t, this.data);

        if (diff < 0) {
            return  new Node<T>(this.order, this.data, this.left.insert(t), this.right);
        }
        else if (diff > 0) {
            return new Node<T>(this.order, this.data, this.left, this.right.insert(t));
        } else {
            return new Node<T>(this.order, this.data, this.left,
                 new Node<T>(this.order, t, new Leaf<T>(this.order), this.right));
        }
    }

    public boolean present(T t) {
        if (this.order.compare(this.data, t) == 0) {
            return true;
        }
        else {
            return this.left.present(t) || this.right.present(t);
        }
    }

    public T leftMost() {
        if (!this.left.youLeaf()) {
            return this.left.leftMost(); 
        }
        else return this.data;
    }

    public boolean youLeaf() {
        return false;
    }

    public IABST<T> getRight() {
        T leftMostItem = this.leftMost();
        if (this.left.youLeaf() && this.right.youLeaf()) {
            return new Leaf<T>(this.order);
        } else {
            return new Node<T>(this.order, this.data, this.left.getRightHelper(leftMostItem), this.right);
        }
    }
    
    public IABST<T> getRightHelper(T leftMost) {
        if (this.order.compare(this.data, leftMost) != 0) {
            return new Node<T>(this.order, this.data, this.left.getRightHelper(leftMost), this.right);
        }
        // assuming that leftmost is the smallest item in the tree, 
        // and identical values are always going to the right
        else if (this.order.compare(this.data, leftMost) == 0 && !(this.right.youLeaf())) {
            return new Node<T>(this.order, this.data, new Leaf<T>(this.order), this.right.getRightHelper(leftMost));
        } else {
            return new Leaf<T>(this.order);
        }
    }

    public boolean sameTree(IABST<T> givenTree) {
        if (this.order.compare(this.data, givenTree.getData()) == 0) {
            return this.right.sameTree(givenTree.getRightField()) && 
            this.left.sameTree(givenTree.getLeftField());
        }
        else {
            return false;
        }
    }

    public boolean sameData(IABST<T> givenTree) {
        if (givenTree.present(this.data)) {
            return this.left.sameData(givenTree) && this.right.sameData(givenTree);
        }
        else {
            return false;
        }
    }

    public IList<T> buildList() {
    return new ConsList<T>(this.leftMost(), this.getRight().buildList());
    }
}


class Book {
    String title;
    String author;
    int price;
    Book(String title, String author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
}

class BooksByTitle implements  Comparator<Book> {

    public int compare(Book b1, Book b2) {
          return b1.title.compareTo(b2.title);
    }

}

class BooksByAuthor implements Comparator<Book> {
    public int compare(Book b1, Book b2) {
        return b1.author.compareTo(b2.author);
    }
}

class BooksByPrice implements Comparator<Book> {
    
    public int compare(Book b1, Book b2) {
        return b1.price - b2.price;
    }
}

 
// empty generic list
class MtList<T> implements IList<T> {
  public <U> IList<U> map(IFunc<T, U> f) {
    return new MtList<U>();
  }

  public <R> R foldr(IFunc2<T, R, R> func, R base) {
    return base;
  }

  public <U> U findSolutionOrElse(IFunc<T, U> convert, IPred<U> pred, U backup) {
    return backup;
  }
}
 
// non-empty generic list
class ConsList<T> implements IList<T> {
  T first;
  IList<T> rest;
 
  ConsList(T first, IList<T> rest) {
    this.first = first;
    this.rest = rest;
  }
 
  public <U> IList<U> map(IFunc<T, U> f) {
    return new ConsList<U>(f.apply(this.first), this.rest.map(f));
  }

  public <R> R foldr(IFunc2<T, R, R> func, R base) {
    return func.apply(this.first, this.rest.foldr(func, base));
  }

  public <U> U findSolutionOrElse(IFunc<T, U> convert, IPred<U> pred, U backup) {
    if (pred.apply(convert.apply(this.first))) {
      return convert.apply(this.first);
    } else {
      return this.rest.findSolutionOrElse(convert, pred, backup);
    }
  }
}


class  findSum implements IFunc2<Integer, Integer, Integer> {

    public Integer apply(Integer num1, Integer num2) {
        return num1 + num2;
    }

}

class ExamplesGenerics {

        Book b1 = new Book("Lord of love", "Karma", 50);
        Book b2 = new Book("kingdom of love", "Nesrien", 45);
        Book b3 = new Book("Gen Z", "Gena Ortiga", 60);
        
        Comparator<Book> priceComp = new BooksByPrice();
        Comparator<Book> titleComp = new BooksByTitle();
        Comparator<Book> authorComp = new BooksByAuthor();

        boolean testComp(Tester t) {
            return t.checkExpect(priceComp.compare(b2, b3), -15) &&
            t.checkExpect(titleComp.compare(b1, b2), -31) && 
            t.checkExpect(authorComp.compare(b3, b1), -4);
        }

        /**
         *                 Karma "b1"
         *          /                      \
         *  Gena Ortiga "b3"             Nesrin "b2"
         */
        IABST<Book> authorCompLeaf = new Leaf<Book>(authorComp);
        IABST<Book> righTree = new Node<Book>(authorComp, b2, authorCompLeaf, authorCompLeaf);
        IABST<Book> lefTree = new Node<Book>(authorComp, b3, authorCompLeaf, authorCompLeaf);
        IABST<Book> middleTree = new Node<Book>(authorComp, b1, lefTree, righTree);

        Book b4 = new Book("Night of the dreems", "Ahmed", 90);
        IABST<Book> newLeft = new Node<Book>(authorComp, b3, 
            new Node<Book>(authorComp, b4, authorCompLeaf, authorCompLeaf), authorCompLeaf);
        IABST<Book> ahmedInserted = new Node<Book>(authorComp, b1, newLeft, righTree);
        
        /*
                                      karma "b1"
                                /                     \
                        Gena Ortiga "b3"           Nesrin "b2"
                      /
                  Ahmed "b4"
         */


        IList<Book> bookList = new ConsList<Book>(b4, 
            new ConsList<Book>(b3, new ConsList<Book>(b2, new ConsList<Book>(b2, new MtList<Book>()))));
    
        boolean testInsert(Tester t) {
          return  t.checkExpect(middleTree.insert(b4), ahmedInserted); 
        }

        boolean testPresent(Tester t) {
            return t.checkExpect(middleTree.present(b4), false) &&
                   t.checkExpect(ahmedInserted.present(b4), true) &&
                   t.checkExpect(ahmedInserted.present(b3), true) &&
                   t.checkExpect(ahmedInserted.present(b2), true);
        }


        boolean testGetLeftMost(Tester t) {
            return t.checkExpect(middleTree.leftMost(), b3);
        }

        boolean testGetRight(Tester t) {
            return t.checkExpect(ahmedInserted.getRight(), middleTree);
        }

        // boolean testBuildList(Tester t) {
        //     return t.checkExpect(ahmedInserted.buildList(), bookList);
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
        ExamplesGenerics gens = new ExamplesGenerics();
        IList<Book> result = gens.ahmedInserted.buildList(); 
        System.out.println(result);
        // ============================================================

        // NORMAL MODE: runs the full test suite (has the 60ms timeout,
        // fine for a plain run, awkward if you're paused at a breakpoint)
        Tester.runReport(new ExamplesGenerics(), false, false);
    }
}