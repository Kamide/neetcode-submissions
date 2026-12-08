from collections import defaultdict


class Solution:
    def countComponents(self, order: int, edges: list[list[int]]) -> int:
        adjacency_list = defaultdict[int, set[int]](set)

        for parent, child in edges:
            adjacency_list[parent].add(child)
            adjacency_list[child].add(parent)

        visited = set[int]()

        def dfs(node: int) -> None:
            if node in visited:
                return

            visited.add(node)

            for neighbor in adjacency_list[node]:
                dfs(neighbor)

        components = 0

        for node in range(order):
            if node in visited:
                continue

            components += 1
            dfs(node)

        return components
