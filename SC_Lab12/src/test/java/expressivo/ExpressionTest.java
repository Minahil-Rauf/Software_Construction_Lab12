package expressivo;

import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Comprehensive tests for the Expression ADT.
 * Covers toString(), equals(), hashCode(), immutability, and nested expressions.
 */
public class ExpressionTest {

    /* -------------------- ASSERTIONS -------------------- */
    @Test(expected = AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // ensure -ea flag is on
    }

    /* -------------------- toString() TESTS -------------------- */
    @Test
    public void testConstantToString() {
        Expression zero = Expression.constant(0);
        Expression one = Expression.constant(1);
        Expression pi = Expression.constant(3.14);

        assertEquals("0", zero.toString());
        assertEquals("1", one.toString());
        assertEquals("3.14", pi.toString());
    }

    @Test
    public void testVariableToString() {
        Expression x = Expression.variable("x");
        Expression y = Expression.variable("y");
        Expression foo = Expression.variable("foo");

        assertEquals("x", x.toString());
        assertEquals("y", y.toString());
        assertEquals("foo", foo.toString());
    }

    @Test
    public void testSumToString() {
        Expression one = Expression.constant(1);
        Expression x = Expression.variable("x");
        Expression y = Expression.variable("y");

        Expression sum1 = one.add(x);
        Expression sum2 = x.add(one);
        Expression chainSum = x.add(y).add(one);

        assertEquals("1+x", sum1.toString());
        assertEquals("x+1", sum2.toString());
        assertEquals("x+y+1", chainSum.toString());
    }

    @Test
    public void testProductToString() {
        Expression one = Expression.constant(1);
        Expression x = Expression.variable("x");
        Expression y = Expression.variable("y");

        Expression prod1 = x.multiply(y);
        Expression chainProd = x.multiply(y).multiply(one);

        assertEquals("x*y", prod1.toString());
        assertEquals("x*y*1", chainProd.toString());
    }

    @Test
    public void testNestedParenthesesToString() {
        Expression one = Expression.constant(1);
        Expression a = Expression.variable("a");
        Expression b = Expression.variable("b");
        Expression c = Expression.variable("c");

        Expression sumProd = a.add(b.multiply(c));     // a + b*c
        Expression prodSum = a.multiply(b.add(c));     // a*(b+c)
        Expression nested1 = one.add(a.multiply(b));   // 1 + a*b
        Expression nested2 = one.add(a).multiply(b);   // (1 + a) * b

        assertEquals("a+b*c", sumProd.toString());
        assertEquals("a*(b+c)", prodSum.toString());
        assertEquals("1+a*b", nested1.toString());
        assertEquals("(1+a)*b", nested2.toString());
    }

    @Test
    public void testDeeplyNestedExpressions() {
        Expression a = Expression.variable("a");
        Expression b = Expression.variable("b");
        Expression c = Expression.variable("c");
        Expression d = Expression.variable("d");

        Expression expr = a.add(b.multiply(c.add(d))); // a + b*(c+d)
        assertEquals("a+b*(c+d)", expr.toString());
    }

    /* -------------------- equals() TESTS -------------------- */


    @Test
    public void testEqualsVariables() {
        Expression x = Expression.variable("x");
        Expression xCopy = Expression.variable("x");
        Expression y = Expression.variable("y");
        Expression X = Expression.variable("X");

        assertTrue(x.equals(xCopy));
        assertFalse(x.equals(y));
        assertFalse(x.equals(X));
        assertFalse(x.equals(Expression.constant(0)));
    }

    @Test
    public void testEqualsSumsAndProducts() {
        Expression one = Expression.constant(1);
        Expression x = Expression.variable("x");
        Expression y = Expression.variable("y");

        Expression sum1 = one.add(x);
        Expression sum1Copy = one.add(x);
        Expression sum2 = x.add(one);

        Expression prod1 = x.multiply(y);
        Expression prod1Copy = x.multiply(y);
        Expression prod2 = y.multiply(x);

        assertTrue(sum1.equals(sum1Copy));
        assertFalse(sum1.equals(sum2));
        assertFalse(sum1.equals(prod1));

        assertTrue(prod1.equals(prod1Copy));
        assertFalse(prod1.equals(prod2));
        assertFalse(prod1.equals(sum1));
    }

    @Test
    public void testEqualsDifferentGroupings() {
        Expression a = Expression.variable("a");
        Expression b = Expression.variable("b");
        Expression c = Expression.variable("c");

        Expression leftAssoc = a.add(b).add(c);
        Expression rightAssoc = a.add(b.add(c));

        Expression leftProd = a.multiply(b).multiply(c);
        Expression rightProd = a.multiply(b.multiply(c));

        assertFalse(leftAssoc.equals(rightAssoc));
        assertFalse(leftProd.equals(rightProd));
    }

    @Test
    public void testEqualsNestedExpressions() {
        Expression a = Expression.variable("a");
        Expression b = Expression.variable("b");
        Expression c = Expression.variable("c");

        Expression expr1 = a.add(b.multiply(c));    // a + b*c
        Expression expr2 = a.add(b.multiply(c));
        Expression expr3 = (a.add(b)).multiply(c);

        assertTrue(expr1.equals(expr2));
        assertFalse(expr1.equals(expr3));
    }

    /* -------------------- hashCode() TESTS -------------------- */
    @Test
    public void testHashCodeConsistency() {
        Expression one = Expression.constant(1);
        Expression oneCopy = Expression.constant(1);
        Expression x = Expression.variable("x");
        Expression xCopy = Expression.variable("x");

        Expression sum1 = one.add(x);
        Expression sum1Copy = one.add(x);

        assertEquals(one.hashCode(), oneCopy.hashCode());
        assertEquals(x.hashCode(), xCopy.hashCode());
        assertEquals(sum1.hashCode(), sum1Copy.hashCode());
    }

    /* -------------------- IMMUTABILITY TESTS -------------------- */
    @Test
    public void testImmutability() {
        Expression one = Expression.constant(1);
        Expression x = Expression.variable("x");

        Expression sum = one.add(x);
        Expression product = one.multiply(x);

        assertEquals("1", one.toString());
        assertEquals("x", x.toString());
        assertEquals("1+x", sum.toString());
        assertEquals("1*x", product.toString());
    }

    @Test
    public void testDecimalEqualityAndToString() {
        Expression oneInt = Expression.constant(1);
        Expression oneDouble = Expression.constant(1.0);
        Expression pi = Expression.constant(3.14159);

        assertTrue(oneInt.equals(oneDouble));
        assertEquals("1", oneDouble.toString());
        assertEquals("3.14159", pi.toString());
    }

    @Test
    public void testChainedOperationsToString() {
        Expression x = Expression.variable("x");
        Expression y = Expression.variable("y");
        Expression z = Expression.variable("z");

        Expression expr = x.add(y).multiply(z);   // (x+y)*z
        assertEquals("(x+y)*z", expr.toString());
    }

    @Test
    public void testComplexNestedEquals() {
        Expression x = Expression.variable("x");
        Expression y = Expression.variable("y");
        Expression z = Expression.variable("z");

        Expression expr1 = x.add(y).multiply(z);   // (x+y)*z
        Expression expr2 = (x.add(y)).multiply(z);
        Expression expr3 = x.add(y.multiply(z));

        assertTrue(expr1.equals(expr2));
        assertFalse(expr1.equals(expr3));
    }

    @Test
    public void testProductWithConstantOne() {
        Expression x = Expression.variable("x");
        Expression one = Expression.constant(1);

        Expression prod = x.multiply(one);
        assertEquals("x*1", prod.toString());
    }

    @Test
    public void testSumWithZero() {
        Expression x = Expression.variable("x");
        Expression zero = Expression.constant(0);

        Expression sum = x.add(zero);
        assertEquals("x+0", sum.toString());
    }

    @Test
    public void testMultipleNestedParentheses() {
        Expression a = Expression.variable("a");
        Expression b = Expression.variable("b");
        Expression c = Expression.variable("c");
        Expression d = Expression.variable("d");

        Expression expr = (a.add(b)).multiply(c.add(d));   // (a+b)*(c+d)
        assertEquals("(a+b)*(c+d)", expr.toString());
    }
}
