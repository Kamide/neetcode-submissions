final class Solution {
    private record Point(
        int row,
        int column
    ) {
        Point offset(final Point delta) {
            return new Point(
                row + delta.row(),
                column + delta.column()
            );
        }
    }

    private static final class Grid {
        private final char[][] raw;

        Grid(final char[][] raw) {
            this.raw = raw;
        }

        int rows() {
            return raw.length;
        }

        int columns() {
            if (rows() == 0) {
                return 0;
            }

            return raw[0].length;
        }

        boolean contains(final Point point) {
            return (
                point.row() >= 0 &&
                point.row() < rows() &&
                point.column() >= 0 &&
                point.column() < columns()
            );
        }

        int get(final Point point) {
            return raw[point.row()][point.column()];
        }

        void set(
            final Point point,
            final char value
        ) {
            raw[point.row()][point.column()] = value;
        }
    }

    private static final class Cell {
        public static final char OPEN = 'O';
        public static final char CLOSED = 'X';
        public static final char PRESERVED = '#';
    }

    private static final List<Point> DIRECTIONS = List.of(
        new Point(-1, 0),
        new Point(1, 0),
        new Point(0, -1),
        new Point(0, 1)
    );

    private void preserve(
        final Grid grid,
        final Point root
    ) {
        final var stack = new ArrayDeque<Point>();

        stack.push(root);

        do {
            final var point = stack.pop();

            if (grid.contains(point) && grid.get(point) == Cell.OPEN) {
                grid.set(point, Cell.PRESERVED);

                for (final var delta : DIRECTIONS) {
                    final var neighbor = point.offset(delta);

                    stack.push(neighbor);
                }
            }
        } while (!stack.isEmpty());
    }

    public void solve(final char[][] board) {
        final var grid = new Grid(board);

        for (var row = 0; row < grid.rows(); row += 1) {
            preserve(grid, new Point(row, 0));
            preserve(grid, new Point(row, grid.columns() - 1));
        }

        for (var column = 0; column < grid.columns(); column += 1) {
            preserve(grid, new Point(0, column));
            preserve(grid, new Point(grid.rows() - 1, column));
        }

        for (var row = 0; row < grid.rows(); row += 1) {
            for (var column = 0; column < grid.columns(); column += 1) {
                final var point = new Point(row, column);

                switch (grid.get(point)) {
                    case Cell.PRESERVED -> grid.set(point, Cell.OPEN);
                    case Cell.OPEN -> grid.set(point, Cell.CLOSED);
                }
            }
        }
    }
}
