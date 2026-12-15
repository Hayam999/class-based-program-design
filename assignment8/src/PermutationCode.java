import java.util.*;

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

        /**
         * - iterate over the alphabet
         * - for each letter in the alphabet
         * - generate a random number between alphbet length and 0 or 1 accordingly
         * - if the position of this cell in the code array is empty
         * - add the value of this letter in the randomly chosen number.
         * - else
         * - generate another number
         * - stay in this loop until you find an empty cell to add your letter
         * 
         * ^^ what if ? ^^ the random number have been repeated?
         * 
         */
    }

    // produce an encoded String from the given String
    String encode(String source) {
        return ""; // you should complete this method
    }

    // produce a decoded String from the given String
    String decode(String code) {
        return ""; // you should complete this method
    }
}

class ExamplesCode {
    PermutationCode code = new PermutationCode();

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
        PermutationCode result = ex.code;
        System.out.println(result.code + "\nCode Size:" + result.getCodeSize());
        // ============================================================

        // NORMAL MODE: runs the full test suite (has the 60ms timeout,
        // fine for a plain run, awkward if you're paused at a breakpoint)
        // Tester.runReport(new Examples(), false, false);
    }
}