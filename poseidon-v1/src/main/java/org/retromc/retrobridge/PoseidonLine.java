package org.retromc.retrobridge;

/**
 * Checks that this jar is running on the Poseidon line it was built for.
 * <p>
 * Poseidon V1 variant. The V1 jar loads on a V2 server because it is Java 8 bytecode, but its
 * {@code PlayerAuthenticatedEvent} has no {@code HandlerList}, so V2 cannot dispatch it.
 */
final class PoseidonLine {
    static final String NAME = "Project Poseidon V1";

    private PoseidonLine() {
    }

    /**
     * @return why this jar cannot run on the current server, or null if the server matches.
     */
    static String mismatchReason() {
        // HandlerList only exists on Poseidon V2.
        if (classExists("org.bukkit.event.HandlerList")) {
            return "this is the Poseidon V1 jar (RetroBridge-Poseidon-V1) and the server is Poseidon V2. Install RetroBridge-Poseidon-V2-<version>.jar instead.";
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
