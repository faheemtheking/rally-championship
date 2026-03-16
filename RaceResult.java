

import java.util.List;

public interface RaceResult {

    // record a driver's finishing position and points in this race
    void recordResult(Driver driver, int position, int points);

    // get how many points a specific driver got in this race
    int getDriverPoints(Driver driver);

    // get the list of drivers in finishing order
    List<Driver> getResults();
}
