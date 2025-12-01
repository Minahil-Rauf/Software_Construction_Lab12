package expressivo;

public interface Expression {

    int PREC_SUM = 1;
    int PREC_PRODUCT = 2;
    int PREC_ATOM = 3;

    Expression add(Expression that);
    Expression multiply(Expression that);

    @Override
    String toString();
    boolean equals(Object that);
    int hashCode();

    static Expression constant(double value) {
        return new NumberExpression(value);
    }

    static Expression variable(String name) {
        return new VariableExpression(name);
    }

    /** Returns the precedence of this expression. Used for toString. */
    int precedence();

    /** Recursive toString that adds parentheses only when needed */
    default String toStringWithPrecedence(int outerPrec) {
        String s = toString();
        if (this.precedence() < outerPrec) {
            return "(" + s + ")";
        }
        return s;
    }
}
