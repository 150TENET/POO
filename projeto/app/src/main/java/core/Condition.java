package core;

import java.io.Serializable;

/**
 * A condition that can be evaluated to determine whether an automation should fire.
 */
@FunctionalInterface
public interface Condition extends Serializable {
    boolean evaluate();
}