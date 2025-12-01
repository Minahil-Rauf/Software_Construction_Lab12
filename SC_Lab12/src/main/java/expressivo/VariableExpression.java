package expressivo;

public class VariableExpression implements Expression {
    private final String name;

    public VariableExpression(String name) {
        if (!name.matches("[a-zA-Z]+")) throw new IllegalArgumentException();
        this.name = name;
        checkRep();
    }

    private void checkRep() {
        assert name != null && !name.isEmpty();
    }

    public String getName() { return name; }

    @Override
    public Expression add(Expression that) {
        return new SumExpression(this, that);
    }

    @Override
    public Expression multiply(Expression that) {
        return new ProductExpression(this, that);
    }

    @Override
    public String toString() { return name; }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof VariableExpression)) return false;
        return this.name.equals(((VariableExpression)obj).name);
    }

    @Override
    public int hashCode() { return name.hashCode(); }

    @Override
    public int precedence() { return PREC_ATOM; }
}
