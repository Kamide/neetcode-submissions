
class Solution {
    public int[] findOrder(int numberOfCourses, int[][] coursePrereqPairs) {
        Set<Integer>[] courseGraph = new HashSet[numberOfCourses];

        for (var course = 0; course < numberOfCourses; course += 1) {
            courseGraph[course] = new HashSet<>();
        }

        var prereqCount = new int[numberOfCourses];

        for (var pair : coursePrereqPairs) {
            var course = pair[0];
            var prereq = pair[1];

            if (courseGraph[prereq].add(course)) {
                prereqCount[course] += 1;
            }
        }

        var availableCourses = new ArrayDeque<Integer>();

        for (var course = 0; course < numberOfCourses; course += 1) {
            if (prereqCount[course] == 0) {
                availableCourses.offer(course);
            }
        }

        var coursesCompleted = 0;
        var courseOrder = new int[numberOfCourses];

        while (!availableCourses.isEmpty()) {
            var course = availableCourses.poll();

            courseOrder[coursesCompleted] = course;
            coursesCompleted += 1;

            for (var dependentCourse : courseGraph[course]) {
                prereqCount[dependentCourse] -= 1;

                if (prereqCount[dependentCourse] == 0) {
                    availableCourses.offer(dependentCourse);
                }
            }
        }

        var courseOrderIsValid = coursesCompleted == numberOfCourses;

        if (courseOrderIsValid) {
            return courseOrder;
        }

        return new int[] {};
    }
}
