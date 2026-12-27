package com.orctom.jenkins.plugin.buildtimestamp;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ShiftExpressionHelperTest {
    @Test
    void acceptsNonInternedEmptyShift() {
        // An empty form value need not be the interned string literal.
        assertTrue(ShiftExpressionHelper.isShiftExpressionValid(new String()));
    }
}
