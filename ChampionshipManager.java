

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ChampionshipManager {

    // this is the single instance - static means it belongs to the class, not an object
    private static ChampionshipManager instance;

    // static counters to track how many drivers and races we have
    // static means these are shared across everything, not per-object
    private static int totalDrivers = 0;
    private static int totalRaces = 0;

    // lists to store our drivers and race results
    private List<Driver> drivers = new ArrayList<>();
    private List<RallyRaceResult> races = new ArrayList<>();

    // PRIVATE constructor - this is the key part of the singleton pattern
    // nobody outside this class can call "new ChampionshipManager()"
    private ChampionshipManager() {
    }

    // this is how you get the ChampionshipManager instance
    // if it doesn't exist yet, we create it, otherwise we just return the existing one
    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    // add a driver to the championship and increase our counter
    public void registerDriver(Driver driver) {
        drivers.add(driver);
        totalDrivers++;
    }

    // add a race result and increase the race counter
    public void addRaceResult(RallyRaceResult result) {
        races.add(result);
        totalRaces++;
    }

    // return the list of drivers (unmodifiable so nobody can accidentally change it)
    public List<Driver> getDrivers() {
        return Collections.unmodifiableList(drivers);
    }

    // return the list of races
    public List<RallyRaceResult> getRaces() {
        return Collections.unmodifiableList(races);
    }

    // static method - returns all drivers sorted by points (highest first)
    // I sort by comparing b.getPoints() - a.getPoints() which gives descending order
    public static List<Driver> getDriverStandings() {
        List<Driver> sorted = new ArrayList<>(getInstance().drivers);
        sorted.sort((a, b) -> b.getPoints() - a.getPoints());
        return sorted;
    }

    // static method - returns the driver in first place
    public static Driver getLeadingDriver() {
        List<Driver> standings = getDriverStandings();
        if (standings.isEmpty()) {
            return null;
        }
        return standings.get(0); // first in the sorted list = most points
    }

    // static method - adds up all points from all drivers
    public static int getTotalChampionshipPoints() {
        int total = 0;
        for (Driver d : getInstance().drivers) {
            total += d.getPoints();
        }
        return total;
    }

    // simple getters for the static counters
    public static int getTotalDrivers() {
        return totalDrivers;
    }

    public static int getTotalRaces() {
        return totalRaces;
    }
}
