package pipeline;

public final class QaGate {
    private QaGate() {
    }

    /**
     * A run may be published only when nothing failed and nothing errored.
     */
    public static boolean canPublish(int failed, int errors) {
        if (failed < 0 || errors < 0) {
            throw new IllegalArgumentException("counts cannot be negative");
        }
        return failed == 0 && errors == 0;
    }
}
