import java.util.*;

class Source {
    String name;
    double costPerUnit;
    int capacity;

    Source(String name, double costPerUnit, int capacity) {
        this.name = name;
        this.costPerUnit = costPerUnit;
        this.capacity = capacity;
    }
}

class District {
    String name;
    int demand;
    int allocated = 0;

    District(String name, int demand) {
        this.name = name;
        this.demand = demand;
    }
}

public class SmartGridGreedy {

    public static void main(String[] args) {

        // District demands at Hour 06
        List<District> districts = Arrays.asList(
                new District("A", 20),
                new District("B", 15),
                new District("C", 25)
        );

        // Available energy sources at Hour 06
        List<Source> sources = Arrays.asList(
                new Source("Solar", 1.0, 50),
                new Source("Hydro", 1.5, 40)
                // Diesel not available at hour 06
        );

        // Sort sources by cost (cheapest first)
        sources.sort(Comparator.comparingDouble(s -> s.costPerUnit));

        double totalCost = 0;

        // Allocate energy using greedy method
        for (Source source : sources) {
            for (District district : districts) {

                int remainingDemand = district.demand - district.allocated;

                if (remainingDemand > 0 && source.capacity > 0) {
                    int supply = Math.min(remainingDemand, source.capacity);

                    district.allocated += supply;
                    source.capacity -= supply;
                    totalCost += supply * source.costPerUnit;
                }
            }
        }

        // Output results
        System.out.println("Energy Allocation at Hour 06");
        System.out.println("-----------------------------------");
        for (District d : districts) {
            double percentMet = (d.allocated * 100.0) / d.demand;
            System.out.println("District " + d.name +
                    " | Demand: " + d.demand +
                    " | Supplied: " + d.allocated +
                    " | % Met: " + percentMet + "%");
        }

        System.out.println("\nTotal Cost of Energy = Rs. " + totalCost);
    }
}
