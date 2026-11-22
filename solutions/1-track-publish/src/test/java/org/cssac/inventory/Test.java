package org.cssac.inventory;

/**
 * A simplified implementation of a unit testing framework.
 * <p>
 * Provides static assertion methods that verify an expected result against the actual result and
 * throw an AssertionError if the assertion fails. Successful assertions return without errors.
 */
public final class Test {

    /**
     * Prevents instantiation of new Test objects.
     *
     * @throws UnsupportedOperationException if instantiated internally or via Reflection
     */
    private Test() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Test objects cannot be instantiated.");
    }

    /**
     * Verifies whether the expected object is equal to the actual object.
     *
     * @param expected the expected value
     * @param actual the actual value
     * @throws AssertionError if expected does not match actual
     */
    public static void doesEqual(Object expected, Object actual) throws AssertionError {
        if(expected == actual || (expected != null && expected.equals(actual))) {
            return;
        }

        throw new AssertionError("Expected " + expected + ", but got " + actual + ".");
    }

    /**
     * Verifies whether the operation throws the expected exception.
     * 
     * @param expected the expected exception
     * @param operation the operation to execute
     * @throws AssertionError if expected does not match actual or no exception is thrown
     */
    public static void doesThrow(Exception expected, Runnable operation) throws AssertionError {
        try {
            operation.run();
        } catch(Exception actual) {
            Test.doesEqual(expected.getClass(), actual.getClass());
            return;
        }

        throw new AssertionError("Expected " + expected + ", but got nothing.");
    }

}