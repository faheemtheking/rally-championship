
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChampionshipStatistics {

    // private constructor - this class should never be instantiated
    private ChampionshipStatistics() {
    }

    // calculates the average points across all registered drivers
    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        if (drivers == null || drivers.isEmpty()) {
            return 0.0;
        }

        int totalPoints = 0;
        for (Driver d : drivers) {
            totalPoints += d.getPoints();
        }

        return (double) totalPoints / drivers.size();
    }

    // finds which country has the most total points combined from all their drivers
    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        if (drivers == null || drivers.isEmpty()) {
            return "N/A";
        }

        // use a HashMap to add up points per country
        Map<String, Integer> pointsByCountry = new HashMap<>();
        for (Driver d : drivers) {
            String country = d.getCountry();
            int current = pointsByCountry.getOrDefault(country, 0);
            pointsByCountry.put(country, current + d.getPoints());
        }

        // loop through the map to find the country with the highest total
        String bestCountry = null;
        int maxPoints = -1;
        for (Map.Entry<String, Integer> entry : pointsByCountry.entrySet()) {
            if (entry.getValue() > maxPoints) {
                maxPoints = entry.getValue();
                bestCountry = entry.getKey();
            }
        }

        return bestCountry;
    }

    // just returns the total races from the static counter in ChampionshipManager
    public static int getTotalRacesHeld() {
        return ChampionshipManager.getTotalRaces();
    }
}
