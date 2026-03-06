import java.util.*;

public class maxflow {

    static Map<String, Map<String, Integer>> capacity = new HashMap<>();

    public static void main(String[] args) {
        addEdge("KTM","JA",10);
        addEdge("KTM","JB",15);
        addEdge("JA","BS",5);
        addEdge("JB","BS",12);
        addEdge("JA","PH",8);
        addEdge("PH","BS",6);

        System.out.println("Max Flow KTM -> BS = " + edmondsKarp("KTM","BS"));
    }

    static void addEdge(String u,String v,int cap){
        capacity.putIfAbsent(u,new HashMap<>());
        capacity.putIfAbsent(v,new HashMap<>());
        capacity.get(u).put(v,cap);
        capacity.get(v).put(u,0);
    }

    static int edmondsKarp(String s,String t){
        int flow=0;
        while(true){
            Map<String,String> parent=new HashMap<>();
            Queue<String> q=new LinkedList<>();
            q.add(s);
            parent.put(s,null);

            while(!q.isEmpty()&&!parent.containsKey(t)){
                String u=q.poll();
                for(String v:capacity.get(u).keySet()){
                    if(!parent.containsKey(v)&&capacity.get(u).get(v)>0){
                        parent.put(v,u);
                        q.add(v);
                    }
                }
            }
            if(!parent.containsKey(t)) break;

            int bottleneck=Integer.MAX_VALUE;
            String v=t;
            while(!v.equals(s)){
                String u=parent.get(v);
                bottleneck=Math.min(bottleneck,capacity.get(u).get(v));
                v=u;
            }

            v=t;
            while(!v.equals(s)){
                String u=parent.get(v);
                capacity.get(u).put(v,capacity.get(u).get(v)-bottleneck);
                capacity.get(v).put(u,capacity.get(v).get(u)+bottleneck);
                v=u;
            }
            flow+=bottleneck;
        }
        return flow;
    }
}
