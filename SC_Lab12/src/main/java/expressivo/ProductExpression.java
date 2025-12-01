package expressivo;

public class ProductExpression implements Expression {
    private final Expression left, right;

    public ProductExpression(Expression left, Expression right) {
        if (left == null || right == null) throw new IllegalArgumentException();
        this.left = left;
        this.right = right;
        checkRep();
    }

    private void checkRep() {
        assert left != null && right != null;
    }

    @Override
    public Expression add(Expression that) { return new SumExpression(this, that); }

    @Override
    public Expression multiply(Expression that) { return new ProductExpression(this, that); }

    @Override
    public String toString() {
        return left.toStringWithPrecedence(precedence()) + "*" +
                right.toStringWithPrecedence(precedence());
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof ProductExpression)) return false;
        ProductExpression that = (ProductExpression) obj;
        return left.equals(that.left) && right.equals(that.right);
    }

    @Override
    public int hashCode() { return 17 * left.hashCode() + right.hashCode(); }

    @Override
    public int precedence() { return PREC_PRODUCT; }
}
