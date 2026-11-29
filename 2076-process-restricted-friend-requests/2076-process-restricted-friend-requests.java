class Solution {
    int[] par;
    int[] rank;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        par = new int[n];
        rank = new int[n];
        intit(n);
        
        boolean[] result = new boolean[requests.length];
        
        for(int i = 0; i < requests.length; i++){
            int u = requests[i][0];
            int v = requests[i][1];
            boolean can_be_frnds = true;

            if(find(u) != find(v)){
                for(int[] res : restrictions){
                    int x = res[0];
                    int y = res[1];

                    if((find(u) == find(x) && find(v) == find(y)) || (find(u) == find(y) && find(v) == find(x))){
                        can_be_frnds = false;
                        break;
                    }
                }
            }

            if(can_be_frnds){
                union(u, v);
                result[i] = true;
            }
            
        }

        return result;
    }
    
    void intit(int n){
        for(int i = 0; i < n; i++){
            par[i] = i;
        }
    }

    //find parent.
    int find(int x){
        if(x == par[x]){
            return x;
        }

        return par[x] = find(par[x]);
    }

    //union two elements.
    void union(int a, int b){
        int par_a = find(a);
        int par_b = find(b);

        if(rank[par_a] == rank[par_b]){
            par[par_b] = par_a;
            rank[par_a]++;
        }
        else if(rank[par_a] > rank[par_b]){
            par[par_b] = par_a;
        }
        else{
            par[par_a] = par_b;
        }
    }
}