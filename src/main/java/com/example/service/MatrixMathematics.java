package com.example.service;

import com.example.exception.NoSquareException;
import com.example.model.Matrix;

/**
 * Utility class providing mathematical operations on {@link Matrix} objects,
 * such as determinant, cofactor, transpose and inverse.
 * <p>
 * This class contains only static helper methods and cannot be instantiated.
 * </p>
 */
public class MatrixMathematics {

	/**
	 * This class a matrix utility class and cannot be instantiated.
	 */
	private MatrixMathematics(){}


	/**
	 * Computes the determinant of a square matrix.
	 * <p>
	 * The determinant is calculated recursively using cofactor expansion
	 * along the first row. Matrices of size 1 and 2 are handled directly as
	 * base cases.
	 * </p>
	 *
	 * @param matrix the square matrix whose determinant is to be computed
	 * @return the determinant of the given matrix
	 * @throws NoSquareException if the matrix is not square
	 */
	public static double determinant(Matrix matrix) throws NoSquareException {
		if (!matrix.isSquare())
			throw new NoSquareException("matrix need to be square.");
		if (matrix.size() == 1){
			return matrix.getValueAt(0, 0);
		}

		if (matrix.size()==2) {
			return (matrix.getValueAt(0, 0) * matrix.getValueAt(1, 1)) - ( matrix.getValueAt(0, 1) * matrix.getValueAt(1, 0));
		}
		double sum = 0.0;
		for (int i=0; i<matrix.getNcols(); i++) {
			sum += changeSign(i) * matrix.getValueAt(0, i) * determinant(createSubMatrix(matrix, 0, i));
		}
		return sum;
	}

	/**
	 * Determines the sign used in cofactor expansion, i.e. even numbers
	 * have sign + and odd numbers have sign -.
	 *
	 * @param i the row or column index
	 * @return {@code 1} if {@code i} is even, {@code -1} if {@code i} is odd
	 */
	private static int changeSign(int i) {
		if (i%2==0)
			return 1;
		return -1;
	}

	/**
	 * Creates a submatrix by excluding the given row and column from the
	 * original matrix. The original matrix is not modified.
	 *
	 * @param matrix         the source matrix
	 * @param excluding_row  the zero-based index of the row to exclude
	 * @param excluding_col  the zero-based index of the column to exclude
	 * @return a new matrix with one fewer row and one fewer column than the
	 *         source matrix
	 */
	public static Matrix createSubMatrix(Matrix matrix, int excluding_row, int excluding_col) {
		Matrix mat = new Matrix(matrix.getNrows()-1, matrix.getNcols()-1);
		int r = -1;
		for (int i=0;i<matrix.getNrows();i++) {
			if (i==excluding_row)
				continue;
			r++;
			int c = -1;
			for (int j=0;j<matrix.getNcols();j++) {
				if (j==excluding_col)
					continue;
				mat.setValueAt(r, ++c, matrix.getValueAt(i, j));
			}
		}
		return mat;
	}

	/**
	 * Computes the cofactor matrix of the given matrix.
	 * <p>
	 * Each element (i, j) of the result is the determinant of the submatrix
	 * obtained by removing row i and column j, multiplied by the sign
	 * {@code (-1)^(i+j)}.
	 * </p>
	 *
	 * @param matrix the square matrix whose cofactor matrix is to be computed
	 * @return the cofactor matrix, with the same dimensions as the input
	 * @throws NoSquareException if the matrix is not square
	 */
	public static Matrix cofactor(Matrix matrix) throws NoSquareException {
		Matrix mat = new Matrix(matrix.getNrows(), matrix.getNcols());
		for (int i=0;i<matrix.getNrows();i++) {
			for (int j=0; j<matrix.getNcols();j++) {
				mat.setValueAt(i, j, changeSign(i) * changeSign(j) * determinant(createSubMatrix(matrix, i, j)));
			}
		}

		return mat;
	}


	/**
	 * Computes the transpose of a matrix by swapping its rows with its columns.
	 * The original matrix is not modified.
	 *
	 * @param matrix the matrix to transpose
	 * @return a new matrix of size {@code ncols x nrows} containing the
	 *         transposed values
	 */
	public static Matrix transpose(Matrix matrix) {
		Matrix transposedMatrix = new Matrix(matrix.getNcols(), matrix.getNrows());
		for (int i=0;i<matrix.getNrows();i++) {
			for (int j=0;j<matrix.getNcols();j++) {
				transposedMatrix.setValueAt(j, i, matrix.getValueAt(i, j));
			}
		}
		return transposedMatrix;
	}



	/**
	 * Computes the inverse of a matrix, i.e. the matrix A<sup>-1</sup> such that
	 * A<sup>-1</sup> * A = I, where I is the identity matrix.
	 * <p>
	 * A matrix that has an inverse is called non-singular or invertible. If
	 * the matrix does not have an inverse it is called singular. For a
	 * singular matrix the values of the resulting matrix are either
	 * {@code NaN} or {@code Infinity}.
	 * </p>
	 * <p>
	 * Only square matrices have an inverse; this method throws an exception
	 * if the matrix is not square. The inverse is computed as the transpose
	 * of the cofactor matrix (the adjugate) divided by the determinant.
	 * </p>
	 *
	 * @param matrix the square matrix to invert
	 * @return the inverse of the given matrix
	 * @throws NoSquareException if the matrix is not square
	 */
	public static Matrix inverse(Matrix matrix) throws NoSquareException {
		return (transpose(cofactor(matrix)).multiplyByConstant(1.0/determinant(matrix)));
	}


}