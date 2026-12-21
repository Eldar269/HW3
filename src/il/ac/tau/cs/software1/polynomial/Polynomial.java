package il.ac.tau.cs.software1.polynomial;

import java.util.Arrays;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private double[] coefficients;
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[1];
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		int n = coefficients.length;

		double[] coefficientCopy = new double[n];
		for (int i = 0; i < n; i++) {
			coefficientCopy[i] = coefficients[i];
		}

		this.coefficients = coefficientCopy;
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		int n = coefficients.length;

		int largestDegree = 0;
		for (int i = 0; i < n; i++) {
			if (coefficients[i] != 0) {
				largestDegree = i;
			}
		}

		return largestDegree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n >= coefficients.length) {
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
		if (n >= coefficients.length) {
			double[] coefficientsCopy = new double[n+1];
			for (int i = 0; i < coefficients.length; i++) {
				coefficientsCopy[i] = coefficients[i];
			}

			for (int i = coefficients.length; i < n; i++) {
				coefficientsCopy[i] = 0.0;
			}
			coefficientsCopy[n] = c;
			this.coefficients = coefficientsCopy;
			return;
		}
		this.coefficients[n] = c;
		return;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int n = Math.max(polynomial.getDegree(), this.getDegree());

		double[] addedArray = new double[n+1];

		for (int i = 0; i < n+1; i++) {
			addedArray[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(addedArray);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double [] multipliedArray = new double[this.coefficients.length];
		for (int i = 0; i < this.coefficients.length; i++) {
			multipliedArray[i] = a * this.getCoefficient(i);
		}
		return new Polynomial(multipliedArray);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		int n = this.coefficients.length;
		double result = 0.0;
		
		for (int i = 0; i < n; i++) {
			double curr = coefficients[i] * (Math.pow(x, i));
			result = result + curr;
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.coefficients.length <= 1) {
			return new Polynomial();
		}
		int n = this.coefficients.length;

		double [] der = new double[n-1];
		for (int i = 0; i < n - 1; i++) {
			der[i] = coefficients[i+1] * (i+1);
		}

		return new Polynomial(der);
		
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDerivative = this.getFirstDerivation();
		double firstDerivativeComputed = firstDerivative.computePolynomial(x);

		Polynomial secondDerivative= firstDerivative.getFirstDerivation();
		double secondDerivativeComputed = secondDerivative.computePolynomial(x);
		
		return (firstDerivativeComputed == 0 && secondDerivativeComputed != 0);
	}
}
