final class Solution {
    public int[] findRedundantConnection(final int[][] edges) {
        final var uf = new UnionFind(edges.length);

        for (final var edge : edges) {
            final var a = edge[0];
            final var b = edge[1];

            final var rootOfA = uf.find(a);
            final var rootOfB = uf.find(b);

            if (rootOfA == rootOfB) {
                return edge;
            }

            uf.union(rootOfA, rootOfB);
        }

        throw new AssertionError("unreachable");
    }

    private static final class UnionFind {
        private final int[] parentOf;
        private final int[] sizeOf;

        public UnionFind(final int order) {
            final var offset = 1;

            parentOf = new int[order + offset];
            sizeOf = new int[order + offset];

            for (var node = offset; node < order + offset; node += 1) {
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

            if (sizeOf[rootOfB] < sizeOf[rootOfA]) {
                smaller = rootOfB;
                larger = rootOfA;
            }

            parentOf[smaller] = larger;
            sizeOf[larger] += sizeOf[smaller];
        }
    }
}
