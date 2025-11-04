package com.wizardsdungeon;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class MainTest {

    public final String input = "EVARB SEOREH, EPACSE MOOR 42!";
    public final String output = "BRAVE HEROES, ESCAPE ROOM 42!";

    @Test
    void verifiesSumOfTwoNumbers() {
        int result = Main.add(2, 3);
        assert result == 5 : "Expected sum of 2 and 3 to be 5, but got " + result;
    }

    @Test
    void reverseRunes_reversesSimpleText() {
        String result = Main.reverseRunes("input");

        Assertions.assertEquals("tupni", result);
    }
    
    @Test
    void reverseRunes_reversesSimpleMultiWordText() {
        String result = Main.reverseRunes("input and stuff");

        Assertions.assertEquals("tupni dna ffuts", result);
    }

    @Test
    void reverseRunes_doesNotReverseNumberText() {
        String result = Main.reverseRunes("4567");

        Assertions.assertEquals("4567", result);
    }

    @Test
    void reverseRunes_reversesTextWithNumbersAndPunctuationPreserved() {
        String result = Main.reverseRunes(input);

        Assertions.assertEquals(output, result);
    }
}