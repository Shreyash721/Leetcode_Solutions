class Solution{
    public int[][] validArrangement(int[][] pairs){
        Map<Integer,Stack<Integer>> map=new HashMap<>();
        Map<Integer,Integer> in=new HashMap<>(),out=new HashMap<>();

        for(int[] p:pairs){
            map.computeIfAbsent(p[0],k->new Stack<>()).push(p[1]);
            out.put(p[0],out.getOrDefault(p[0],0)+1);
            in.put(p[1],in.getOrDefault(p[1],0)+1);
        }

        int start=pairs[0][0];
        for(int node:out.keySet()){
            if(out.get(node)>in.getOrDefault(node,0)){
                start=node;
                break;
            }
        }

        List<Integer> path=new ArrayList<>();
        Stack<Integer> st=new Stack<>();
        st.push(start);

        while(!st.isEmpty()){
            int node=st.peek();
            if(map.containsKey(node)&&!map.get(node).isEmpty()){
                st.push(map.get(node).pop());
            }else{
                path.add(st.pop());
            }
        }

        int n=pairs.length;
        int[][] ans=new int[n][2];
        for(int i=0;i<n;i++){
            ans[i][0]=path.get(n-i);
            ans[i][1]=path.get(n-i-1);
        }
        return ans;
    }
}