package com.example.model;

/**
 * Represents a two-dimensional matrix of double values.
 * <p>
 * The matrix keeps track of its number of rows and columns alongside the
 * underlying data array, and provides basic operations such as element
 * access, squareness checks and scalar multiplication.
 * </p>
 */
public class Matrix {

	/** The number of rows in this matrix. */
	private int nrows;

	/** The number of columns in this matrix. */
	private int ncols;

	/** The underlying two-dimensional array holding the matrix values. */
	private double[][] data;

	/**
	 * Creates an empty matrix with no data allocated.
	 * The dimensions are 0 and the data array is {@code null} until
	 * {@link #setData(double[][])} or {@link #setValues(double[][])} is called.
	 */
	public Matrix() {
	}

	/**
	 * Returns the underlying data array of this matrix.
	 *
	 * @return the two-dimensional array containing the matrix values
	 */
	public double[][] getData() {
		return data;
	}

	/**
	 * Sets the underlying data array and updates the number of rows and
	 * columns accordingly.
	 * <p>
	 * The number of rows is taken from {@code data.length} and the number of
	 * columns from {@code data[0].length}.
	 * </p>
	 *
	 * @param data the two-dimensional array of values; must not be {@code null}
	 *             and must contain at least one row
	 * @throws NullPointerException           if {@code data} is {@code null}
	 * @throws ArrayIndexOutOfBoundsException if {@code data} has no rows
	 */
	public void setData(double[][] data) {
		this.data = data;
		this.nrows = data.length;
		this.ncols = data[0].length;
	}

	/**
	 * Creates a matrix with the given dimensions, with all values
	 * initialized to {@code 0.0}.
	 *
	 * @param nrow the number of rows
	 * @param ncol the number of columns
	 * @throws NegativeArraySizeException if {@code nrow} or {@code ncol} is negative
	 */
	public Matrix(int nrow, int ncol) {
		this.nrows = nrow;
		this.ncols = ncol;
		data = new double[nrow][ncol];
	}

	/**
	 * Returns the number of rows in this matrix.
	 *
	 * @return the number of rows
	 */
	public int getNrows() {
		return nrows;
	}

	/**
	 * Sets the number of rows of this matrix.
	 * <p>
	 * Note that this does not resize the underlying data array.
	 * </p>
	 *
	 * @param nrows the number of rows
	 */
	public void setNrows(int nrows) {
		this.nrows = nrows;
	}

	/**
	 * Returns the number of columns in this matrix.
	 *
	 * @return the number of columns
	 */
	public int getNcols() {
		return ncols;
	}

	/**
	 * Sets the number of columns of this matrix.
	 * <p>
	 * Note that this does not resize the underlying data array.
	 * </p>
	 *
	 * @param ncols the number of columns
	 */
	public void setNcols(int ncols) {
		this.ncols = ncols;
	}

	/**
	 * Returns the underlying array of values of this matrix.
	 * This is equivalent to {@link #getData()}.
	 *
	 * @return the two-dimensional array containing the matrix values
	 */
	public double[][] getValues() {
		return data;
	}

	/**
	 * Sets the underlying array of values of this matrix.
	 * <p>
	 * Unlike {@link #setData(double[][])}, this method does not update the
	 * number of rows and columns.
	 * </p>
	 *
	 * @param values the two-dimensional array of values
	 */
	public void setValues(double[][] values) {
		this.data = values;
	}

	/**
	 * Sets the value at the specified position in this matrix.
	 *
	 * @param row   the zero-based row index
	 * @param col   the zero-based column index
	 * @param value the value to store at the given position
	 * @throws ArrayIndexOutOfBoundsException if the row or column index is out of range
	 */
	public void setValueAt(int row, int col, double value) {
		data[row][col] = value;
	}

	/**
	 * Returns the value at the specified position in this matrix.
	 *
	 * @param row the zero-based row index
	 * @param col the zero-based column index
	 * @return the value at the given position
	 * @throws ArrayIndexOutOfBoundsException if the row or column index is out of range
	 */
	public double getValueAt(int row, int col) {
		return data[row][col];
	}

	/**
	 * Checks whether this matrix is square, i.e. has the same number of
	 * rows and columns.
	 *
	 * @return {@code true} if the number of rows equals the number of columns,
	 *         {@code false} otherwise
	 */
	public boolean isSquare() {
		return nrows == ncols;
	}

	/**
	 * Returns the size of this matrix if it is square.
	 *
	 * @return the number of rows (equal to the number of columns) if this
	 *         matrix is square, or {@code -1} if it is not square
	 */
	public int size() {
		if (isSquare())
			return nrows;
		return -1;
	}

	/**
	 * Multiplies every element of this matrix by the given constant and
	 * returns the result as a new matrix. This matrix is not modified.
	 *
	 * @param constant the scalar value to multiply each element by
	 * @return a new {@code Matrix} of the same dimensions containing the
	 *         scaled values
	 */
	public Matrix multiplyByConstant(double constant) {
		Matrix mat = new Matrix(nrows, ncols);
		for (int i = 0; i < nrows; i++) {
			for (int j = 0; j < ncols; j++) {
				mat.setValueAt(i, j, data[i][j] * constant);
			}
		}
		return mat;
	}
}