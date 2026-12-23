final class Solution {
    public static void transpose(final int[][] matrix) {
        for (var row = 0; row < matrix.length; row += 1) {
            for (var column = row + 1; column < matrix[row].length; column += 1) {
                final var swap = matrix[row][column];
                matrix[row][column] = matrix[column][row];
                matrix[column][row] = swap;
            }
        }
    }

    public static void flipRows(final int[][] matrix) {
        for (final var row : matrix) {
            for (int left = 0, right = row.length - 1; left < right; left += 1, right -= 1) {
                int swap = row[left];
                row[left] = row[right];
                row[right] = swap;
            }
        }
    }

    public void rotate(final int[][] matrix) {
        transpose(matrix);
        flipRows(matrix);
    }
}
