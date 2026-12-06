type Course = number
type Prereq = number

const CourseState = {
  PENDING: 0,
  TAKING: 1,
  COMPLETED: 2,
} as const

type State = (typeof CourseState)[keyof typeof CourseState]

class Solution {
  findOrder(numberOfCourses: number, coursePrereqPairs: [Course, Prereq][]): Course[] {
    const courseGraph: Record<Prereq, Set<Course>> = Array
      .from({ length: numberOfCourses })
      .map(() => new Set<Course>())

    for (const [course, prereq] of coursePrereqPairs) {
      courseGraph[prereq].add(course)
    }

    const courseOrder: Course[] = []

    const state: Record<Course, State> = Array
      .from<State>({ length: numberOfCourses })
      .fill(CourseState.PENDING)

    function canComplete(course: Course): boolean {
      switch (state[course]) {
        case CourseState.PENDING:
          state[course] = CourseState.TAKING

          for (const nextCourse of courseGraph[course]) {
            if (!canComplete(nextCourse)) {
              return false
            }
          }

          state[course] = CourseState.COMPLETED

          courseOrder.push(course)
          return true

        // hasCycle
        case CourseState.TAKING:
          return false

        case CourseState.COMPLETED:
          return true
      }
    }

    for (let course = 0; course < numberOfCourses; course += 1) {
      if (!canComplete(course)) {
        return []
      }
    }

    return courseOrder.reverse()
  }
}
