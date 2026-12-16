package org.ioopm.calculator.ast.symbolicexpression.binary;

import org.ioopm.calculator.ast.symbolicexpression.SymbolicExpression;
import org.ioopm.calculator.ast.symbolicexpression.atom.Constant;
import org.ioopm.calculator.parser.Environment;

/**
 * The multiplication of a left-hand side value with a right-hand side value.
 */
public class Multiplication extends Binary
{
    public Multiplication(SymbolicExpression lhs, SymbolicExpression rhs){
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
            return new Constant( ((Constant) lhsEvaled).get() * ((Constant) rhsEvaled).get());
        }
        return new Multiplication(lhsEvaled, rhsEvaled);
    }

    @Override 
    public String getName()
    {
        return "*";
    }

    @Override 
    public String stringExpression()
    {
        return lhs.stringExpression() + "*"  + rhs.stringExpression();
    }
}