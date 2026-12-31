class Solution {
    private static final char VISITED = '*';

    private static final int[][] DIRECTIONS = {
        {-1, 0},
        {1, 0},
        {0, -1},
        {0, 1},
    };

    public boolean exist(char[][] board, String word) {
        var length = word.length();
        if (length == 0)
            return true;

        var height = board.length;
        if (height == 0)
            return false;

        var width = board[0].length;
        if (width == 0)
            return false;

        if (length > height * width)
            return false;

        for (var row = 0; row < height; row++)
            for (var column = 0; column < width; column++)
                if (search(board, word, length, height, width, row, column, 0))
                    return true;

        return false;
    }

    private boolean search(char[][] board, String word, int length, int height, int width, int row, int column, int index) {
        if (index == length)
            return true;

        if (row < 0 || row >= height || column < 0 || column >= width)
            return false;

        var target = word.charAt(index);
        if (target == VISITED)
            return false;

        var source = board[row][column];
        if (source != target)
            return false;

        board[row][column] = VISITED;

        try {
            for (var direction : DIRECTIONS)
                if (search(board, word, length, height, width, row + direction[0], column + direction[1], index + 1))
                    return true;

            return false;
        } finally {
            board[row][column] = source;
        }
    }
}
