class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        var rows = matrix.length;

        switch (rows) {
            case 0: return List.of();
            case 1: return Arrays.stream(matrix[0]).boxed().toList();
        }

        var columns = matrix[0].length;
        var order = new ArrayList<Integer>(rows * columns);

        int top = 0,
            bottom = rows - 1,
            left = 0,
            right = columns - 1;

        while (top <= bottom && left <= right) {
            for (var column = left; column <= right; column += 1)
                order.add(matrix[top][column]);

            top += 1;

            for (var row = top; row <= bottom; row += 1)
                order.add(matrix[row][right]);

            right -= 1;

            if (top <= bottom) {
                for (var column = right; column >= left; column -= 1)
                    order.add(matrix[bottom][column]);

                bottom -= 1;
            }

            if (left <= right) {
                for (var row = bottom; row >= top; row -= 1)
                    order.add(matrix[row][left]);

                left += 1;
            }
        }

        return order;
    }
}
