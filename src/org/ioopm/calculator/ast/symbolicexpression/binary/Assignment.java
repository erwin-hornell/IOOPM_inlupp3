package org.ioopm.calculator.ast.symbolicexpression.binary;

import org.ioopm.calculator.ast.symbolicexpression.SymbolicExpression;
import org.ioopm.calculator.ast.symbolicexpression.atom.Variable;
import org.ioopm.calculator.exceptions.IllegalAssignmentException;
import org.ioopm.calculator.parser.Environment;

/**
 * The assignment of a left-hand side value to a right-hand side variable.
 */
public class Assignment extends Binary{


    public Assignment(SymbolicExpression lhs, Variable rhs)
    {
        super(lhs, rhs);
    }

    @Override 
    public SymbolicExpression eval(Environment env)
    {
        if(rhs.isNamedConstant())
        {
            throw new IllegalAssignmentException("Error: cannot redefine named constant " + rhs.getName());
        }
        SymbolicExpression lhsEvaled = lhs.eval(env);
        if(lhsEvaled.isComand()) return lhsEvaled;
        env.put((Variable) rhs, lhsEvaled);

        return lhsEvaled;
    }

    @Override
    public String getName()
    {
        return "=";
    }
    
    @Override 
    public String stringExpression()
    {
        return lhs.stringExpression() + "-"  + rhs.stringExpression();
    }
}