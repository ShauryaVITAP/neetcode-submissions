
class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < prerequisites.length; i++) {
            int a = prerequisites[i][0];
            int b = prerequisites[i][1];

            graph.get(b).add(a);
        }

        boolean[] visited = new boolean[numCourses];
        boolean[] path = new boolean[numCourses];

        for (int i = 0; i < numCourses; i++) {
            if (!dfs(i, graph, visited, path)) {
                return false;
            }
        }

        return true;
    }

    public boolean dfs(int node, ArrayList<ArrayList<Integer>> graph,
                       boolean[] visited, boolean[] path) {

        if (path[node]) {
            return false;
        }

        if (visited[node]) {
            return true;
        }

        visited[node] = true;
        path[node] = true;

        for (int i = 0; i < graph.get(node).size(); i++) {
            int next = graph.get(node).get(i);

            if (!dfs(next, graph, visited, path)) {
                return false;
            }
        }

        path[node] = false;

        return true;
    }
}
