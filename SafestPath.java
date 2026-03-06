import java.util.*;

public class SafestPath {

    static class Edge {
        String to;
        double prob;
        Edge(String t, double p) { to = t; prob = p; }
    }

    static Map<String, List<Edge>> graph = new HashMap<>();

    public static void main(String[] args) {
        addEdge("KTM","JA",0.90);
        addEdge("KTM","JB",0.80);
        addEdge("JA","PH",0.95);
        addEdge("JA","BS",0.70);
        addEdge("JB","BS",0.90);
        addEdge("JB","JA",0.60);
        addEdge("PH","BS",0.85);

        dijkstraSafest("KTM");
    }

    static void addEdge(String u, String v, double p) {
        graph.computeIfAbsent(u,k->new ArrayList<>()).add(new Edge(v,p));
    }

    static void dijkstraSafest(String start) {
        Map<String, Double> dist = new HashMap<>();
        Map<String, String> parent = new HashMap<>();
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingDouble(dist::get));

        for(String node: graph.keySet()) dist.put(node, Double.MAX_VALUE);
        dist.put(start, 0.0);
        pq.add(start);

        while(!pq.isEmpty()) {
            String u = pq.poll();
            for(Edge e : graph.getOrDefault(u,new ArrayList<>())) {
                double w = -Math.log(e.prob);
                if(dist.get(u)+w < dist.getOrDefault(e.to,Double.MAX_VALUE)) {
                    dist.put(e.to, dist.get(u)+w);
                    parent.put(e.to, u);
                    pq.add(e.to);
                }
            }
        }

        for(String node: dist.keySet()) {
            if(node.equals(start)) continue;
            System.out.print("Safest path to " + node + ": ");
            printPath(parent, node);
            System.out.printf("  Probability = %.3f\n", Math.exp(-dist.get(node)));
        }
    }

    static void printPath(Map<String,String> parent, String v) {
        if(parent.get(v)!=null) printPath(parent,parent.get(v));
        System.out.print(v+" ");
    }
}
