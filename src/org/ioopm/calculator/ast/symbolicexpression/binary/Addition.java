package org.ioopm.calculator.ast.symbolicexpression.binary;

import org.ioopm.calculator.ast.symbolicexpression.SymbolicExpression;
import org.ioopm.calculator.ast.symbolicexpression.atom.Constant;
import org.ioopm.calculator.parser.Environment;

/**
 * A summation with a left-hand side value and a right-hand side value.
 */
public class Addition extends Binary
{
    public Addition(SymbolicExpression lhs, SymbolicExpression rhs){
        super(lhs, rhs);
    }

    @Override 
    public SymbolicExpression eval(Environment env)
    {
        SymbolicExpression lhsEvaled = lhs.eval(env);
        SymbolicExpression rhsEvaled = rhs.eval(env);
        if(lhsEvaled.isComand()) return lhsEvaled;
        if(rhsEvaled.isComand()) return rhsEvaled;
        if(lhsEvaled.isConstant() && rhsEvaled.isConstant())
        {
            return new Constant( ((Constant) lhsEvaled).get() + ((Constant) rhsEvaled).get());
        }
        return new Addition(lhsEvaled, rhsEvaled);
    }

    

    @Override
    public String toString() {
        return super.toString();
    }

    @Override 
    public String getName()
    {
        return "+";
    }

    @Override 
    public String stringExpression()
    {
        return lhs.stringExpression() + "+"  + rhs.stringExpression();
    }
}