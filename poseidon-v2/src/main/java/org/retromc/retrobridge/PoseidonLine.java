package org.retromc.retrobridge;

/**
 * Checks that this jar is running on the Poseidon line it was built for.
 * <p>
 * Poseidon V2 variant. A V1 server on Java 8 already rejects this jar's Java 25 bytecode. This covers a
 * V1 server running on a newer JVM, where the jar would load and then fail on the missing {@code HandlerList}.
 */
final class PoseidonLine {
    static final String NAME = "Project Poseidon V2";

    private PoseidonLine() {
    }

    /**
     * @return why this jar cannot run on the current server, or null if the server matches.
     */
    static String mismatchReason() {
        // HandlerList only exists on Poseidon V2.
        if (!classExists("org.bukkit.event.HandlerList")) {
            return "this is the Poseidon V2 jar (RetroBridge-Poseidon-V2) and the server is Poseidon V1. Install RetroBridge-Poseidon-V1-<version>.jar instead.";
        }
        return null;
    }

    private static boolean classExists(String name) {
        try {
            Class.forName(name, false, PoseidonLine.class.getClassLoader());
            return true;
        } catch (ClassNotFoundException | LinkageError e) {
            return false;
        }
    }
}
