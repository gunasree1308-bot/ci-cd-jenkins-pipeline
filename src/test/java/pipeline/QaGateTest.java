package pipeline;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class QaGateTest {

    @Test
    void publishesWhenTheRunIsClean() {
        assertTrue(QaGate.canPublish(0, 0));
    }

    @Test
    void blocksWhenATestFailed() {
        assertFalse(QaGate.canPublish(1, 0));
    }

    @Test
    void blocksWhenATestErrored() {
        assertFalse(QaGate.canPublish(0, 2));
    }

    @Test
    void rejectsNegativeCounts() {
        assertThrows(IllegalArgumentException.class, () -> QaGate.canPublish(-1, 0));
    }
}
