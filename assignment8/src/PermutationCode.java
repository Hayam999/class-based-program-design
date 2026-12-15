import java.util.*;
import tester.*;

/**
 * A class that defines a new permutation code, as well as methods for encoding
 * and decoding of the messages that use this code.
 */
class PermutationCode {
    // The original list of characters to be encoded
    ArrayList<Character> alphabet = new ArrayList<Character>(Arrays.asList(
            'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j',
            'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's',
            't', 'u', 'v', 'w', 'x', 'y', 'z'));

    ArrayList<Character> code = new ArrayList<Character>(26);

    // A random number generator
    Random rand = new Random();

    // Create a new instance of the encoder/decoder with a new permutation code
    PermutationCode() {
        this.code = this.initEncoder();
    }

    // Create a new instance of the encoder/decoder with the given code
    PermutationCode(ArrayList<Character> code) {
        this.code = code;
    }

    int getCodeSize() {
        return this.code.size();
    }

    // Initialize the encoding permutation of the characters
    ArrayList<Character> initEncoder() {
        ArrayList<Character> codeArr = new ArrayList<Character>(26);

        for (int i = 0; i < 26; i++) {
            int pos = this.rand.nextInt(26);

            while (codeArr.contains(this.alphabet.get(pos))) {
                pos = this.rand.nextInt(26);
            }

            codeArr.add(this.alphabet.get(pos));
        }
        return codeArr;

    }

    // produce an encoded String from the given String
    String encode(String source) {
        return this.reverse(this.alphabet, this.code, source);
    }

    // produce a decoded String from the given String
    String decode(String code) {
        return this.reverse(this.code, this.alphabet, code);
    }

    String reverse(ArrayList<Character> from, ArrayList<Character> to, String source) {

        String newStr = "";
        for (int i = 0; i < source.length(); i++) {
            newStr += (to.get(from.indexOf(source.charAt(i))));

        }
        return newStr;
    }
}

class ExamplesCode {
    PermutationCode code = new PermutationCode();

    PermutationCode semiCode = new PermutationCode(new ArrayList<Character>(Arrays.asList(
            'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j',
            'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's',
            't', 'u', 'v', 'w', 'x', 'y', 'z')));
    PermutationCode fixedCode = new PermutationCode(
            new ArrayList<Character>(Arrays.asList('a', 'u', 'n', 'f', 't', 'c', 'r',
                    'h', 'j', 'z', 'g', 's', 'k', 'm', 'v', 'i', 'o', 'l', 'y',
                    'x', 'b', 'e', 'w', 'd', 'q', 'p')));

    void testSemiCode(Tester t) {
        t.checkExpect(semiCode.encode("hello"), "hello");
        t.checkExpect(fixedCode.encode("abcd"), "aunf");
        t.checkExpect(fixedCode.decode("pqdw"), "zyxw");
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
        ExamplesCode ex = new ExamplesCode();
        String result = ex.fixedCode.encode("abcd");
        System.out.println("");
        // ============================================================

        // NORMAL MODE: runs the full test suite (has the 60ms timeout,
        // fine for a plain run, awkward if you're paused at a breakpoint)
        Tester.runReport(new ExamplesCode(), false, false);
    }
}