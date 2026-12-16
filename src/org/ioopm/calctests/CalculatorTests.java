
package org.ioopm.calctests;

import org.ioopm.calculator.ast.symbolicexpression.SymbolicExpression;
import org.ioopm.calculator.ast.symbolicexpression.atom.Variable;
import org.ioopm.calculator.parser.CalculatorParser;
import org.ioopm.calculator.parser.Environment;

import org.ioopm.calculator.exceptions.*;

public class CalculatorTests {
    public static void main(String[] args) {

        System.err.println("\nCalcultor tests");

        if (testElementryFunc()) {
            System.err.println("Elementry function Success");
        } else {
            System.err.println("Elementry function Failed");

        }
        if (testNegation()) {
            System.err.println("Negation Success");
        } else {
            System.err.println("Negation Failed");

        }
        if (testUndefinedVar()) {
            System.err.println("Undefined var Success");
        } else {
            System.err.println("Undefined var Failed");

        }
        if (testVarExpression()) {
            System.err.println("Var as expression Success");
        } else {
            System.err.println("Var as expression Failed");

        }
        if (testDivisionByZero()) {
            System.err.println("Division with zero Success");
        } else {
            System.err.println("Division with zero Failed");

        }
        if (testNamedConstantAssignment()) {
            System.err.println("Division with zero Success");
        } else {
            System.err.println("Division with zero Failed");

        }
    }

    private static boolean testVarExpression() {
        final CalculatorParser parser = new CalculatorParser();
        Environment env = new Environment();
        try {
            SymbolicExpression res = parser.parse("3+x = y", env).eval(env);
            return res.stringExpression().equals("3.0+x")
                    && env.get(new Variable("y")).stringExpression().equals(res.stringExpression());
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean testUndefinedVar() {
        final CalculatorParser parser = new CalculatorParser();
        Environment env = new Environment();
        try {
            SymbolicExpression res = parser.parse("x", env).eval(env);
            return res.stringExpression().equals("x");
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean testNegation() {
        final CalculatorParser parser = new CalculatorParser();
        Environment env = new Environment();
        try {
            SymbolicExpression res = parser.parse("---2", env).eval(env);
            return res.stringExpression().equals("-2.0");
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean testElementryFunc() {
        final CalculatorParser parser = new CalculatorParser();
        Environment env = new Environment();
        try {
            parser.parse("1/(2+8) = a", env).eval(env);

            SymbolicExpression res = parser.parse("-sin(exp(a*a*10))", env).eval(env);
            return res.stringExpression().equals("-0.8935409432921488");
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean testDivisionByZero() {
        final CalculatorParser parser = new CalculatorParser();
        Environment env = new Environment();

        try {
            parser.parse("1/0", env).eval(env);
            return false;
        } catch (IllegalDivisionException e) {
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean testNamedConstantAssignment() {
        final CalculatorParser parser = new CalculatorParser();
        Environment env = new Environment();

        try {
            parser.parse("5=pi", env).eval(env);
            return false;
        } catch (IllegalAssignmentException e) {
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}