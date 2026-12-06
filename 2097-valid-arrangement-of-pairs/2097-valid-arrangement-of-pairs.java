class Solution {
    public static int[][] validArrangement(int[][] pairs) {
        /*step 1 : Build the graph. along with calculate the indegree and outdegree of each node*/
        HashMap<Integer, List<Integer>> graph = new HashMap<>();

        HashMap<Integer, Integer> indegree = new HashMap<>();
        HashMap<Integer, Integer> outdegree = new HashMap<>();

        //building and calculating
        for(int[] edge : pairs){
            int u = edge[0];
            int v = edge[1];

            graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            indegree.put(v, indegree.getOrDefault(v, 0)+1);
            outdegree.put(u, outdegree.getOrDefault(u, 0)+1);
        }

        //step 2 : find the starting_vertex
        // starting_vertex = outdegree[node] - indegree[node] == 1;

        int starting_vertex = pairs[0][0];//initially assume..

        for(int node : graph.keySet()){
            if(outdegree.getOrDefault(node, 0) - indegree.getOrDefault(node, 0) == 1){
                starting_vertex = node;
                break;
            }
        }


        List<Integer> eulerPath = new ArrayList<>();
        dfs(graph, starting_vertex, eulerPath);

        Collections.reverse(eulerPath);
        int[][] result = new int[eulerPath.size() - 1][2];

        for(int i = 0; i < eulerPath.size() - 1; i++){
            result[i][0] = eulerPath.get(i);
            result[i][1] = eulerPath.get(i+1);
        }
        
        return result;

    }

    static void dfs(HashMap<Integer, List<Integer>> graph, int curr, List<Integer> eulerPath){
        while(graph.containsKey(curr) && graph.get(curr).size() != 0){
            int neighbor = graph.get(curr).remove(graph.get(curr).size() - 1);
            dfs(graph, neighbor, eulerPath);
        }

        eulerPath.add(curr);
    }
}