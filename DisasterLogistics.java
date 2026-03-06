import java.util.*;

public class DisasterLogistics {

    static class Edge {
        String to;
        double safety;
        int capacity;

        Edge(String to, double safety, int capacity) {
            this.to = to;
            this.safety = safety;
            this.capacity = capacity;
        }
    }

    static Map<String, List<Edge>> graph = new HashMap<>();

    public static void main(String[] args) {
        buildGraph();

        System.out.println("Safest Route KTM → PH:");
        safestPath("KTM", "PH");

        System.out.println("\nSafest Route KTM → BS:");
        safestPath("KTM", "BS");

        System.out.println("\nMaximum Supply Flow KTM → BS:");
        maxFlow("KTM", "BS");
    }

    static void addEdge(String from, String to, double safety, int cap) {
        graph.computeIfAbsent(from, k -> new ArrayList<>()).add(new Edge(to, safety, cap));
    }

    static void buildGraph() {
        addEdge("KTM", "JA", 0.90, 10);
        addEdge("KTM", "JB", 0.80, 15);
        addEdge("JA", "PH", 0.95, 8);
        addEdge("JA", "BS", 0.70, 5);
        addEdge("JB", "BS", 0.90, 12);
        addEdge("JB", "JA", 0.60, 4);
        addEdge("PH", "BS", 0.85, 6);
    }

    // ---------------- SAFEST PATH (DIJKSTRA) ----------------
    static void safestPath(String start, String end) {
        Map<String, Double> dist = new HashMap<>();
        Map<String, String> prev = new HashMap<>();
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingDouble(dist::get));

        for (String node : graph.keySet()) dist.put(node, Double.MAX_VALUE);
        dist.put(start, 0.0);
        pq.add(start);

        while (!pq.isEmpty()) {
            String u = pq.poll();
            for (Edge e : graph.getOrDefault(u, new ArrayList<>())) {
                double weight = -Math.log(e.safety);
                if (dist.get(u) + weight < dist.getOrDefault(e.to, Double.MAX_VALUE)) {
                    dist.put(e.to, dist.get(u) + weight);
                    prev.put(e.to, u);
                    pq.add(e.to);
                }
            }
        }

        List<String> path = new ArrayList<>();
        for (String at = end; at != null; at = prev.get(at))
            path.add(at);
        Collections.reverse(path);

        double probability = Math.exp(-dist.get(end));

        System.out.println("Path: " + path);
        System.out.printf("Safety Probability: %.3f\n", probability);
    }

    // ---------------- MAX FLOW (FORD-FULKERSON) ----------------
    static void maxFlow(String source, String sink) {
        Map<String, Map<String, Integer>> capacity = new HashMap<>();

        for (String u : graph.keySet()) {
            capacity.putIfAbsent(u, new HashMap<>());
            for (Edge e : graph.get(u)) {
                capacity.get(u).put(e.to, e.capacity);
                capacity.putIfAbsent(e.to, new HashMap<>());
                capacity.get(e.to).putIfAbsent(u, 0);
            }
        }

        int flow = 0;
        while (true) {
            Map<String, String> parent = new HashMap<>();
            Queue<String> q = new LinkedList<>();
            q.add(source);
            parent.put(source, null);

            while (!q.isEmpty() && !parent.containsKey(sink)) {
                String u = q.poll();
                for (String v : capacity.get(u).keySet()) {
                    if (!parent.containsKey(v) && capacity.get(u).get(v) > 0) {
                        parent.put(v, u);
                        q.add(v);
                    }
                }
            }

            if (!parent.containsKey(sink)) break;

            int bottleneck = Integer.MAX_VALUE;
            String v = sink;
            while (!v.equals(source)) {
                String u = parent.get(v);
                bottleneck = Math.min(bottleneck, capacity.get(u).get(v));
                v = u;
            }

            v = sink;
            while (!v.equals(source)) {
                String u = parent.get(v);
                capacity.get(u).put(v, capacity.get(u).get(v) - bottleneck);
                capacity.get(v).put(u, capacity.get(v).get(u) + bottleneck);
                v = u;
            }

            flow += bottleneck;
        }

        System.out.println("Maximum Trucks Per Hour: " + flow);
    }
}
