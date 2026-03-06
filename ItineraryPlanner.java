import java.util.*;

public class ItineraryPlanner {

    static List<TouristSpot> spots = new ArrayList<>();

    public static void main(String[] args) {

        loadSampleData();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter available time (hours): ");
        int availableTime = sc.nextInt();

        System.out.print("Enter budget: ");
        int budget = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter interest (culture/nature/adventure): ");
        String interest = sc.nextLine().toLowerCase();

        List<TouristSpot> path = greedyPlan(availableTime, budget, interest);

        displayPath(path);
    }

    // ---------------- LOAD DATA ----------------
    static void loadSampleData() {
        spots.add(new TouristSpot("Pashupatinath Temple", 27.7104, 85.3488, 100, 6, 18,
                Arrays.asList("culture", "religious")));

        spots.add(new TouristSpot("Swayambhunath Stupa", 27.7149, 85.2906, 200, 7, 17,
                Arrays.asList("culture", "heritage")));

        spots.add(new TouristSpot("Garden of Dreams", 27.7125, 85.3176, 150, 9, 21,
                Arrays.asList("nature", "relaxation")));

        spots.add(new TouristSpot("Chandragiri Hills", 27.6616, 85.2054, 700, 9, 17,
                Arrays.asList("nature", "adventure")));

        spots.add(new TouristSpot("Kathmandu Durbar Square", 27.7048, 85.3076, 100, 10, 17,
                Arrays.asList("culture", "heritage")));
    }

    // ---------------- GREEDY ALGORITHM ----------------
    static List<TouristSpot> greedyPlan(int availableTime, int budget, String interest) {

        List<TouristSpot> result = new ArrayList<>();
        Set<TouristSpot> visited = new HashSet<>();

        TouristSpot current = spots.get(0); // Start from first spot
        int totalCost = 0;
        int totalTime = 0;

        while (true) {
            TouristSpot bestSpot = null;
            double bestScore = -9999;

            for (TouristSpot s : spots) {
                if (visited.contains(s)) continue;

                if (totalCost + s.entryFee > budget) continue;

                int visitTime = 2; // assume 2 hours per place
                if (totalTime + visitTime > availableTime) continue;

                double score = 0;

                if (s.tags.contains(interest)) score += 5;

                score -= DistanceUtil.distance(current, s);
                score -= s.entryFee / 100.0;

                if (score > bestScore) {
                    bestScore = score;
                    bestSpot = s;
                }
            }

            if (bestSpot == null) break;

            result.add(bestSpot);
            visited.add(bestSpot);
            totalCost += bestSpot.entryFee;
            totalTime += 2;
            current = bestSpot;
        }

        return result;
    }

    // ---------------- DISPLAY PATH ----------------
    static void displayPath(List<TouristSpot> path) {
        System.out.println("\nSuggested Itinerary Path:");
        int totalCost = 0;

        for (TouristSpot s : path) {
            System.out.println("→ " + s.name + " (Fee: " + s.entryFee + ")");
            totalCost += s.entryFee;
        }

        System.out.println("Total Spots Visited: " + path.size());
        System.out.println("Total Cost: " + totalCost);
        System.out.println("Estimated Time Used: " + (path.size() * 2) + " hours");
    }
}
