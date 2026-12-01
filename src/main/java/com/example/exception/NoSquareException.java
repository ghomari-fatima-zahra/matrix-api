package com.example.exception;

/**
 * Checked exception thrown when an operation that requires a square matrix
 * (i.e. a matrix with the same number of rows and columns) is attempted on a
 * matrix that is not square.
 * <p>
 * For example, computing the determinant or the inverse of a matrix is only
 * defined for square matrices.
 * </p>
 */
public class NoSquareException extends Exception {

	/**
	 * Constructs a new {@code NoSquareException} with no detail message.
	 */
	public NoSquareException() {
		super();
		// TODO Auto-generated constructor stub

	}

	/**
	 * Constructs a new {@code NoSquareException} with the specified detail message.
	 *
	 * @param message the detail message describing why the exception was thrown
	 */
	public NoSquareException(String message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

}