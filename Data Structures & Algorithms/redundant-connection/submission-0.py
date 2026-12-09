from collections import defaultdict

type Node = int
type Pair[T] = list[T]  # tuple[T, T]


class Solution:
    def findRedundantConnection(self, edges: list[Pair[Node]]) -> Pair[Node]:
        adjacency_list = defaultdict[Node, set[Node]](set)

        def would_create_cycle(source: Node, target: Node) -> bool:
            visited = {source}

            def dfs(node: Node) -> bool:
                if node == target:
                    return True

                for neighbor in adjacency_list[node]:
                    if neighbor in visited:
                        continue

                    visited.add(neighbor)

                    if dfs(neighbor):
                        return True

                return False

            return dfs(source)

        for source, target in edges:
            if would_create_cycle(source, target):
                return [source, target]

            adjacency_list[source].add(target)
            adjacency_list[target].add(source)

        raise AssertionError("unreachable")
