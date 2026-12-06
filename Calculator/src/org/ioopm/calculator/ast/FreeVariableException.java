package org.ioopm.calculator.ast;

public class FreeVariableException extends RuntimeException {

  /**
   * Creates an exception for an illegal assignment.
   * @param message the error message describing the illegal assignment
  */
  public FreeVariableException(String message)
  {
    super(message);
  }
}
