package expressivo;

public class NumberExpression implements Expression {
    private final double value;

    public NumberExpression(double value) {
        if (value < 0 || Double.isNaN(value) || Double.isInfinite(value))
            throw new IllegalArgumentException();
        this.value = value;
        checkRep();
    }

    private void checkRep() {
        assert value >= 0;
        assert !Double.isNaN(value) && !Double.isInfinite(value);
    }

    public double getValue() { return value; }

    @Override
    public Expression add(Expression that) {
        return new SumExpression(this, that);
    }

    @Override
    public Expression multiply(Expression that) {
        return new ProductExpression(this, that);
    }

    @Override
    public String toString() {
        if (value % 1 == 0) return Integer.toString((int) value);
        return Double.toString(value);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof NumberExpression)) return false;
        return Double.compare(this.value, ((NumberExpression)obj).value) == 0;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(value);
    }

    @Override
    public int precedence() { return PREC_ATOM; }
}
