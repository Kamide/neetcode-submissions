from collections import defaultdict, deque

type Parent = int
type Child = int


class Solution:
    def canFinish(
        self,
        required: int,
        prerequisites: list[tuple[Child, Parent]],
    ) -> bool:
        graph = defaultdict[Parent, set[Child]](set)
        pending = defaultdict[Child, set[Parent]](set)

        for child, parent in prerequisites:
            graph[parent].add(child)
            pending[child].add(parent)

        available = deque(
            course
            for course in range(required)
            if not pending[course]
        )

        completed = 0

        while available:
            parent = available.popleft()
            completed += 1

            for child in graph[parent]:
                pending[child].remove(parent)

                if not pending[child]:
                    available.append(child)

        return completed == required
