final public class Solution {
    public boolean validTree(final int order, final int[][] edges) {
        if (edges.length != order - 1) {
            return false;
        }

        final var components = new UnionFind(order);

        for (final var edge : edges) {
            final var a = edge[0];
            final var b = edge[1];

            final var rootOfA = components.find(a);
            final var rootOfB = components.find(b);

            if (rootOfA == rootOfB) {
                return false;
            }

            components.union(rootOfA, rootOfB);
        }

        return true;
    }

    private static class UnionFind {
        private final int[] parentOf;
        private final int[] sizeOf;

        public UnionFind(final int order) {
            parentOf = new int[order];
            sizeOf = new int[order];

            for (var node = 0; node < order; node += 1) {
                parentOf[node] = node;
                sizeOf[node] = 1;
            }
        }

        public int find(int node) {
            while (parentOf[node] != node) {
                node = parentOf[node] = parentOf[parentOf[node]];
            }

            return node;
        }

        public void union(final int rootOfA, final int rootOfB) {
            var smaller = rootOfA;
            var larger = rootOfB;

            if (sizeOf[rootOfA] > sizeOf[rootOfB]) {
                smaller = rootOfB;
                larger = rootOfA;
            }

            parentOf[smaller] = larger;
            sizeOf[larger] += sizeOf[smaller];
        }
    }
}
