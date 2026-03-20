package Expressions;

public class NotExpression implements Expression{
    private final Expression expr;


    public NotExpression(Expression expr){
        this.expr=expr;
    }

    @Override
    public boolean interpret(String context) {
        return !expr.interpret(context);
    }

}
