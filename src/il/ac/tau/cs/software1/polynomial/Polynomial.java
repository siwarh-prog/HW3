package il.ac.tau.cs.software1.polynomial;

import java.util.Arrays;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[] {0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = Arrays.copyOf(coefficients, coefficients.length);
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for (int i = coefficients.length - 1; i >= 0; i--) {
			if (coefficients[i] != 0) {
				return i;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n < 0 || n >= coefficients.length) {
			return 0;
		}
		return coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n < coefficients.length) {
			coefficients[n] = c;
		} else {
			double[] newCo = new double[n + 1];
			System.arraycopy(coefficients, 0, newCo, 0, coefficients.length);
			newCo[n] = c;
			this.coefficients = newCo;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		double[] co1 = this.coefficients;
		double[] co2 = polynomial.coefficients;

		if (co1.length < co2.length) {
			double[] temp = co1;
			co1 = co2;
			co2 = temp;
		}

		double[] outCo = new double[co1.length];

		for (int i = 0; i < co2.length; i++) {
			outCo[i] = co1[i] + co2[i];
		}

		System.arraycopy(co1, co2.length, outCo, co2.length,
				co1.length - co2.length);

		return new Polynomial(outCo);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] outCo = new double[coefficients.length];

		for (int i = 0; i < coefficients.length; i++) {
			outCo[i] = coefficients[i] * a;
		}

		return new Polynomial(outCo);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double output = 0;

		for (int deg = 0; deg < coefficients.length; deg++) {
			output += Math.pow(x, deg) * coefficients[deg];
		}

		return output;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (coefficients.length <= 1) {
			return new Polynomial();
		}

		double[] outCo = new double[coefficients.length - 1];

		for (int deg = 1; deg < coefficients.length; deg++) {
			outCo[deg - 1] = coefficients[deg] * deg;
		}

		return new Polynomial(outCo);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDev = this.getFirstDerivation();
		Polynomial secDev = firstDev.getFirstDerivation();

		return firstDev.computePolynomial(x) == 0
				&& secDev.computePolynomial(x) != 0;
	}
}
