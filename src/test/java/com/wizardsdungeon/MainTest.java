package com.wizardsdungeon;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void verifiesSumOfTwoNumbers() {
        int result = Main.add(2, 3);
        assert result == 5 : "Expected sum of 2 and 3 to be 5, but got " + result;
    }
}