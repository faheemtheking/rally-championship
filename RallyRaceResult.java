

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RallyRaceResult implements RaceResult {

    private String raceName;
    private String location;

    // LinkedHashMap stores driver -> points, and keeps insertion order
    // so position 1 is always the first entry we added
    private Map<Driver, Integer> results = new LinkedHashMap<>();

    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
    }

    public String getRaceName() {
        return raceName;
    }

    public String getLocation() {
        return location;
    }

    // records a result AND immediately adds the points to the driver object
    @Override
    public void recordResult(Driver driver, int position, int points) {
        results.put(driver, points);
        driver.addPoints(points); // update the driver's total championship points too
    }

    // returns how many points this driver got in this specific race
    @Override
    public int getDriverPoints(Driver driver) {
        // getOrDefault returns 0 if the driver is not in the map
        return results.getOrDefault(driver, 0);
    }

    // returns the list of drivers in finishing order (1st to last)
    @Override
    public List<Driver> getResults() {
        return new ArrayList<>(results.keySet());
    }

    // prints the race results nicely to the console
    public void printResults() {
        System.out.println("Race: " + raceName + " (" + location + ")");
        int position = 1;
        for (Map.Entry<Driver, Integer> entry : results.entrySet()) {
            System.out.println("  Position " + position + ": "
                    + entry.getKey().getName() + " - " + entry.getValue() + " points");
            position++;
        }
    }
}
