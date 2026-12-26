class Solution {
    public void setZeroes(int[][] matrix) {
        var rowLen = matrix.length;
        if (rowLen == 0)
            return;

        var colLen = matrix[0].length;
        var firstColHasZero = false;

        for (var r = 0; r < rowLen; r += 1) {
            if (matrix[r][0] == 0)
                firstColHasZero = true;

            for (var c = 1; c < colLen; c += 1)
                if (matrix[r][c] == 0)
                    matrix[r][0] = matrix[0][c] = 0;
        }

        for (var r = rowLen - 1; r >= 0; r -= 1) {
            for (var c = colLen - 1; c >= 1; c -= 1)
                if (matrix[r][0] == 0 || matrix[0][c] == 0)
                    matrix[r][c] = 0;

            if (firstColHasZero)
                matrix[r][0] = 0;
        }
    }
}
