package core;

import java.io.Serializable;

/**
 * Functional interface representing an action to execute on devices.
 *
 * NOTE: When using binary (Java) serialization, implementations must be
 * named (non-lambda) classes that also implement Serializable.
 * For JSON persistence, lambdas work fine because actions are not serialized —
 * they are reconstructed at startup (e.g. via DemoData).
 */
@FunctionalInterface
public interface Action extends Serializable {
    void execute();
}