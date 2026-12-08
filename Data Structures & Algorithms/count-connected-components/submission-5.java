
final public class Solution {
    public int countComponents(final int order, final int[][] edges) {
        final var uf = new UnionFind(order);
        var components = order;

        for (final var edge : edges) {
            final var a = edge[0];
            final var b = edge[1];

            final var rootOfA = uf.find(a);
            final var rootOfB = uf.find(b);

            if (rootOfA == rootOfB) {
                continue;
            }

            uf.union(rootOfA, rootOfB);
            components -= 1;
        }

        return components;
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

            if (sizeOf[rootOfB] < sizeOf[rootOfA]) {
                smaller = rootOfB;
                larger = rootOfA;
            }

            parentOf[smaller] = larger;
            sizeOf[larger] += sizeOf[smaller];
        }
    }
}
