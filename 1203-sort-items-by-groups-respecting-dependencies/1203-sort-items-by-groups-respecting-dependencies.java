class Solution {
    class Edge {
        int src;
        int dest;

        public Edge(int s, int d){
            this.src = s;
            this.dest = d;
        }

    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for(int i = 0; i < n; i++){
            if(group[i] == -1){
                group[i] = m++;
            }
        }

        ArrayList<Edge>[] graph1 = new ArrayList[n];
        int[] indegree1 = new int[n];
        CreateGraph1(graph1, indegree1, beforeItems);
        List<Integer> itemsorder = toposort(graph1, indegree1);
        if(itemsorder.size() != n){
            return new int[] {};
        }

        ArrayList<Edge>[] graph2 = new ArrayList[m];
        int[] indegree2 = new int[m];
        CreateGraph2(graph2, indegree2, beforeItems, group);
        List<Integer> grouporder = toposort(graph2, indegree2);
        if(grouporder.size() != m){
            return new int[] {};
        }

        HashMap<Integer, List<Integer>> map = new HashMap<>();
        for(int i = 0; i < m; i++){
            map.put(i, new ArrayList<>());
        }

        for(int i = 0; i < n; i++){
            int item = itemsorder.get(i);
            int group_vertex = group[item];
            map.get(group_vertex).add(item);
        }

        int[] ans = new int[n];
        int index = 0;

        for(int i = 0; i < m; i++){
            int group_vertex = grouporder.get(i);
            for(Integer num : map.get(group_vertex)){
                ans[index] = num;
                index++;
            }
        }

        return ans;




    }

    public List<Integer> toposort(ArrayList<Edge>[] graph, int[] indegree){

        List<Integer> list = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < graph.length; i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            Integer curr = q.remove();
            list.add(curr);

            for(int i = 0; i < graph[curr].size(); i++){
                Edge e = graph[curr].get(i);
                indegree[e.dest]--;
                if(indegree[e.dest] == 0){
                    q.add(e.dest);
                }
            }
        }

        return list.size() == graph.length ? list : new ArrayList<>();
    }

    void CreateGraph1(ArrayList<Edge>[] graph, int[] indegree, List<List<Integer>> beforeItems){
        //initialization..
        for(int i = 0; i < graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        for(int i = 0; i < beforeItems.size(); i++){
            for(int j = 0; j < beforeItems.get(i).size(); j++){
                int u = i;
                int v = beforeItems.get(i).get(j);
                graph[v].add(new Edge(v, u));
                indegree[u]++;
            }
        }

    }

    void CreateGraph2(ArrayList<Edge>[] graph, int[] indegree, List<List<Integer>> beforeItems, int[] group){
        for(int i = 0; i < graph.length; i++){
            graph[i] = new ArrayList<>();
        }
        // HashSet<Long> set = new HashSet<>();

        for(int i = 0; i < beforeItems.size(); i++){
            for(int j = 0; j < beforeItems.get(i).size(); j++){
                int v = i;
                int u = beforeItems.get(i).get(j);

                if (group[u] != group[v]) {

                    int source = group[u];
                    int dest = group[v];

                    // long key = (long) source * graph.length + dest;
                    graph[source].add(new Edge(source, dest));
                    indegree[dest]++;

                    // if (set.add(key)) {
                    //     graph[source].add(new Edge(source, dest));
                    //     indegree[dest]++;
                    // }
                }
            }
        }
    }
}