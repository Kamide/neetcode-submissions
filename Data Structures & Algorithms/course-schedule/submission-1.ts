type Course = number
type Prereq = number

class Solution {
  canFinish(numCourses: number, prerequisites: [Course, Prereq][]): boolean {
    const graph = new Map<Course, Set<Prereq>>()

    for (const [course, prereq] of prerequisites) {
      let prereqs = graph.get(course)
      if (prereqs == null) {
        prereqs = new Set()
        graph.set(course, prereqs)
      }
      prereqs.add(prereq)
    }

    const visiting = new Set<Course>()
    const visited = new Set<Course>()

    function hasCycle(course: Course) {
      if (visiting.has(course)) {
        return true
      }

      if (visited.has(course)) {
        return false
      }

      visiting.add(course)

      const prereqs = graph.get(course)
      if (prereqs != null) {
        for (const prereq of prereqs) {
          if (hasCycle(prereq)) {
            return true
          }
        }
      }

      visiting.delete(course)
      visited.add(course)

      return false
    }

    for (let course = 0; course < numCourses; course += 1) {
      if (hasCycle(course)) {
        return false
      }
    }

    return true
  }
}
