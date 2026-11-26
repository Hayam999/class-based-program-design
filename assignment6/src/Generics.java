import java.util.*;
import tester.*;

abstract class ABST<T> {
   Comparator<T> order;

   ABST (Comparator<T> order) {
    this.order = order;
   }
}

class Leaf<T> extends ABST<T> {

    Leaf(Comparator<T> order) {
        super(order);
    }
}

class Node<T> extends ABST<T> {
    T data;
    ABST<T> left;
    ABST<T> right;
    
    Node(Comparator<T> order, T data, ABST<T> left, ABST<T> right) {
        super(order);
        this.data = data;
        this.left = left;
        this.right = right;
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
        ABST<Book> authorCompLeaf = new Leaf<Book>(authorComp);
        ABST<Book> righTree = new Node<Book>(authorComp, b2, authorCompLeaf, authorCompLeaf);
        ABST<Book> lefTree = new Node<Book>(authorComp, b3, authorCompLeaf, authorCompLeaf);
        ABST<Book> middleTree = new Node<Book>(authorComp, b1, authorCompLeaf, authorCompLeaf);



    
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
        Tester.runReport(new ExamplesGenerics(), false, false);
    }
}