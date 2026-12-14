
package org.ioopm.calculator.ast;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

public class EnvironmentStack extends Environment {

    // Scope
    private Deque<Environment> environments = new ArrayDeque<>();

    /**
     * Creates an environment stack with the given global environment.
     *
     * @param globalEnvironment the global environment to place at the bottom of the stack
     */
    public EnvironmentStack(Environment globalEnvironment) {
        environments.push(globalEnvironment);
    }

    /**
     * Pushes a new, empty environment onto the stack.
     */
    public void pushEnvironment() {
        environments.push(new Environment());
    }

    /**
     * Removes the top environment from the stack.
     */
    public void popEnvironment() {
        environments.pop();
    }

    /**
     * Searches for a variable in the environment stack, starting from the top.
     *
     * @param key the variable to search for
     * @return the value associated with the variable, or null if it is not found
     */
    @Override
    public SymbolicExpression get(Object key) {
        Iterator<Environment> iterator = environments.iterator();

        while (iterator.hasNext()) {
            Environment environment = iterator.next();

            if (environment.containsKey(key)) {
                return environment.get(key);
            }
        }

        return null;
    }

    /**
     * Adds or updates a variable in the top environment of the stack.
     *
     * @param key the variable to store
     * @param value the value associated with the variable
     * @return the previous value associated with the variable, or null if there was no previous value
     */
    @Override
    public SymbolicExpression put(Variable key, SymbolicExpression value) {
        return environments.peek().put(key, value);
    }
}