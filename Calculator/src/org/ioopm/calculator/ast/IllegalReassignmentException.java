package org.ioopm.calculator.ast;

public class IllegalReassignmentException extends RuntimeException {
   /**
   * Creates an exception for an illegal reassignment.
   * @param message the error message describing the illegal reassignment
  */
  public IllegalReassignmentException(String message)
  {
    super(message);
  }
}
