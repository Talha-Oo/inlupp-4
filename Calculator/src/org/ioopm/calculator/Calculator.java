
package org.ioopm.calculator;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.CalculatorParser;
import org.ioopm.calculator.parser.IllegalExpressionException;
import org.ioopm.calculator.parser.SyntaxErrorException;

public class Calculator {
  public static void main(String[] args) throws IOException {

    Scanner scanner = new Scanner(System.in);

    // skapa tom enviroment och parser
    final CalculatorParser parser = new CalculatorParser();
    final Environment store = new Environment();
    final Map<String, FunctionDeclaration> functions = new HashMap<>();
    FunctionDeclaration currentFunction = null;

    final EvaluationVisitor evaluationVisitor = new EvaluationVisitor(functions);
    final NamedConstantChecker namedConstantChecker = new NamedConstantChecker();
    final ReassignmentChecker reassignmentChecker = new ReassignmentChecker();
    final FunctionBodyChecker functionBodyChecker = new FunctionBodyChecker();

    int expressionsEntered = 0;
    int successfullyEvaluated = 0;
    int fullyEvaluated = 0;

    while (true) {
      // läser från stdin
      System.out.print("Please enter an expression: ");
      if (!scanner.hasNextLine()) {
        break;
      }

      String input = scanner.nextLine();

      // skicka till parser och hantera varje case
      SymbolicExpression result;
      try {
        result = parser.parse(input, store);
      } catch (SyntaxErrorException e) {
        System.out.println(e.getMessage());
        continue;
      } catch (IllegalExpressionException e) {
        System.out.println(e.getMessage());
        continue;
      }

      // Hantera funktionsdefinitioner
      if (currentFunction != null) {
        if (result instanceof End) {

          if (functionBodyChecker.check(currentFunction, store)) {
            functions.put(currentFunction.getName(), currentFunction);
            System.out.println("Function registered.");
          } else {
            System.out.println("Function rejected.");
          }

          currentFunction = null;

        } else if (result instanceof FunctionDeclaration) {
          System.out.println("Cannot declare a function inside another function.");
        } else {
          currentFunction.getBody().getExpressions().add(result);
        }

        continue;
      }

      // Hantera kommandon, men inte End
      if (result.isCommand() && !(result instanceof End)) {
        if (result == Quit.instance()) {
          System.out.println();
          System.out.println("Goodbye!");

          System.out.println("Expressions entered: " + expressionsEntered);
          System.out.println("Successfully evaluated: " + successfullyEvaluated);
          System.out.println("Fully evaluated: " + fullyEvaluated);

          break;
        } else if (result == Clear.instance()) {
          store.clear();
          System.out.println("");

        } else if (result == Vars.instance()) {
          System.out.println(store);
          System.out.println("");
        }

        continue;
      }

      // Starta en ny funktionsdefinition
      if (result instanceof FunctionDeclaration) {
        currentFunction = (FunctionDeclaration) result;
        continue;
      }

      // End får inte användas utanför en funktionsdefinition
      if (result instanceof End) {
        System.out.println("Unexpected 'end'.");
        continue;
      }

      // Utvärdera vanliga uttryck
      expressionsEntered++;

      Environment backup = new Environment(store);

      try {
        // Checks
        if (!namedConstantChecker.check(result) ||
            !reassignmentChecker.check(result)) {
          continue;
        }

        SymbolicExpression ans = evaluationVisitor.evaluate(result, store);
        Variable v = new Variable("ans");

        store.put(v, ans);

        if (ans.isConstant()) {
          fullyEvaluated++;
        }

        System.out.println("> Result: " + ans);
        System.out.println();
        successfullyEvaluated++;

      } catch (SyntaxErrorException e) {

        System.out.println("Invalid syntax, try again");
        store.clear();
        store.putAll(backup);

      } catch (IllegalExpressionException e) {

        System.out.println("Illegal expression, try again");
        store.clear();
        store.putAll(backup);

      } catch (IllegalAssignmentException e) {

        System.out.println(e.getMessage());
        store.clear();
        store.putAll(backup);

      } catch (FreeVariableException e) {

        System.out.println(e.getMessage());
        store.clear();
        store.putAll(backup);
      }
    }

    scanner.close();
  }
}
