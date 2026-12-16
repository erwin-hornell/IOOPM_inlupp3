package org.ioopm.calculator.ast.symbolicexpression.binary;

import org.ioopm.calculator.exceptions.IllegalDivisionException;

import org.ioopm.calculator.ast.symbolicexpression.SymbolicExpression;
import org.ioopm.calculator.ast.symbolicexpression.atom.Constant;
import org.ioopm.calculator.parser.Environment;

/**
 * The division of a left-hand side value over a right-hand side value.
 */
public class Division extends Binary
{
    public Division(SymbolicExpression lhs, SymbolicExpression rhs){
        super(lhs, rhs);
    }

    @Override 
    public SymbolicExpression eval(Environment env)
    {
        SymbolicExpression lhsEvaled = lhs.eval(env);
        SymbolicExpression rhsEvaled = rhs.eval(env);
        if(lhsEvaled.isComand()) return lhsEvaled;
        if(rhsEvaled.isComand()) return rhsEvaled;

        if(((Constant) rhsEvaled).get() == 0)
        {
            // throw exception
            throw new IllegalDivisionException("Cannot divide with 0");
        }

        if(lhsEvaled.isConstant() && rhsEvaled.isConstant())
        {
            return new Constant( ((Constant) lhsEvaled).get() / ((Constant) rhsEvaled).get());
        }
        return new Division(lhsEvaled, rhsEvaled);
    }

    @Override 
    public String getName()
    {
        return "/";
    }

    @Override 
    public String stringExpression()
    {
        return lhs.stringExpression() + "/"  + rhs.stringExpression();
    }
}