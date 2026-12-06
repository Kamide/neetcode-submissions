
class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        var graph = new HashMap<Integer, Set<Integer>>();

        for (var course = 0; course < numCourses; course += 1) {
            graph.put(course, new HashSet<>());
        }

        for (var tmp : prerequisites) {
            var course = tmp[0];
            var prereq = tmp[1];

            graph.get(course).add(prereq);
        }

        var taking = new HashSet<Integer>();
        var completed = new HashSet<Integer>();

        for (var course = 0; course < numCourses; course += 1) {
            if (!canComplete(course, graph, taking, completed)) {
                return false;
            }
        }

        return true;
    }

    private boolean canComplete(
        int course,
        Map<Integer, Set<Integer>> graph,
        Set<Integer> taking,
        Set<Integer> completed
    ) {
        if (completed.contains(course)) {
            return true;
        }

        if (!taking.add(course)) {
            return false;
        }

        for (var prerequisite : graph.get(course)) {
            if (!canComplete(prerequisite, graph, taking, completed)) {
                return false;
            }
        }

        taking.remove(course);
        completed.add(course);

        return true;
    }
}
