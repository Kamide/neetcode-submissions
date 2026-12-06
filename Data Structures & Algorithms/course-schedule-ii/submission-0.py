from collections import defaultdict, deque

type Course = int
type Prereq = int


class Solution:
    def findOrder(
        self,
        number_of_courses: int,
        course_prereq_pairs: list[tuple[Course, Prereq]],
    ) -> list[int]:
        course_graph = defaultdict[Prereq, set[Course]](set)
        pending_courses = defaultdict[Course, set[Prereq]](set)

        for course, prereq in course_prereq_pairs:
            course_graph[prereq].add(course)
            pending_courses[course].add(prereq)

        available_courses = deque(
            course
            for course in range(number_of_courses)
            if not pending_courses.get(course)
        )

        course_order: list[Course] = []

        while available_courses:
            prereq = available_courses.popleft()
            course_order.append(prereq)

            for course in course_graph[prereq]:
                pending_courses[course].remove(prereq)

                if not pending_courses[course]:
                    available_courses.append(course)

        course_order_is_valid = len(course_order) == number_of_courses
        return course_order if course_order_is_valid else []
