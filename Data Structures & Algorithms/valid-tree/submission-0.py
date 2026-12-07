from collections import defaultdict


class Solution:
    def validTree(self, n: int, edges: list[tuple[int, int]]) -> bool:
        adjacency_list = defaultdict[int, set[int]](set)

        for parent, child in edges:
            adjacency_list[parent].add(child)
            adjacency_list[child].add(parent)

        visited = set[int]()

        def is_acyclic_from(node: int, parent: int | None) -> bool:
            if node in visited:
                return False

            visited.add(node)

            for neighbor in adjacency_list[node]:
                if neighbor == parent:
                    continue

                if not is_acyclic_from(neighbor, node):
                    return False

            return True

        start = next(iter(adjacency_list.keys()), None)

        if start is None:
            # An empty graph is not a tree.
            # One node by itself is a tree.
            return n == 1

        return (
            is_acyclic_from(start, None)
            # Every node must be connected for the graph to be a tree.
            # Otherwise, we have a forest, not a tree.
            and len(visited) == n
        )
