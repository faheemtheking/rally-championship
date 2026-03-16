

import java.util.List;

public class RallyChampionship {

    public static void main(String[] args) {

        // get the singleton instance of ChampionshipManager
        // note: we can't do "new ChampionshipManager()" because the constructor is private
        ChampionshipManager manager = ChampionshipManager.getInstance();

        // --- CREATE CARS ---
        // gravel cars for Rally Finland (rough gravel roads need lots of suspension travel)
        GravelCar gravelToyota  = new GravelCar("Toyota",  "GR Yaris Rally1", 380, 270.0);
        GravelCar gravelHyundai = new GravelCar("Hyundai", "i20 N Rally1",    375, 265.0);

        // asphalt cars for Monte Carlo Rally (smooth tarmac roads, run more downforce)
        AsphaltCar asphaltToyota  = new AsphaltCar("Toyota",  "GR Yaris Rally1", 380, 420.0);
        AsphaltCar asphaltHyundai = new AsphaltCar("Hyundai", "i20 N Rally1",    375, 410.0);
        AsphaltCar asphaltFord    = new AsphaltCar("Ford",    "Puma Rally1",     370, 400.0);

        // --- REGISTER DRIVERS ---
        // each driver gets a car injected at creation (Dependency Injection)
        // they start with gravel cars for the first race
        Driver ogier    = new Driver("Sébastien Ogier",  "France",  gravelToyota);
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", gravelToyota);
        Driver taanak   = new Driver("Ott Tänak",        "Estonia", gravelHyundai);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", gravelHyundai);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(taanak);
        manager.registerDriver(neuville);

        // --- RACE 1: RALLY FINLAND (gravel surface) ---
        RallyRaceResult race1 = new RallyRaceResult("Rally Finland", "Jyväskylä");
        race1.recordResult(ogier,     1, 25); // 1st gets 25 points
        race1.recordResult(taanak,    2, 18); // 2nd gets 18 points
        race1.recordResult(rovanpera, 3, 15); // 3rd gets 15 points
        race1.recordResult(neuville,  4, 12); // 4th gets 12 points
        manager.addRaceResult(race1);

        // --- SWITCH CARS before Race 2 ---
        // drivers swap to asphalt-spec cars for the Monaco tarmac roads
        // this shows how setCar() works and demonstrates car switching
        ogier.setCar(asphaltToyota);
        rovanpera.setCar(asphaltToyota);
        taanak.setCar(asphaltHyundai);
        neuville.setCar(asphaltFord);

        // --- RACE 2: MONTE CARLO RALLY (asphalt surface) ---
        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        race2.recordResult(rovanpera, 1, 25);
        race2.recordResult(neuville,  2, 18);
        race2.recordResult(ogier,     3, 15);
        race2.recordResult(taanak,    4, 12);
        manager.addRaceResult(race2);

        // --- PRINT CHAMPIONSHIP STANDINGS ---
        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        List<Driver> standings = ChampionshipManager.getDriverStandings();
        for (int i = 0; i < standings.size(); i++) {
            System.out.println((i + 1) + ". " + standings.get(i));
        }

        // --- CHAMPIONSHIP LEADER ---
        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        Driver leader = ChampionshipManager.getLeadingDriver();
        System.out.println(leader.getName() + " with " + leader.getPoints() + " points");

        // --- CHAMPIONSHIP STATISTICS ---
        List<Driver> allDrivers = manager.getDrivers();
        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.getTotalDrivers());
        System.out.println("Total Races: "   + ChampionshipStatistics.getTotalRacesHeld());
        System.out.printf("Average Points Per Driver: %.2f%n",
                ChampionshipStatistics.calculateAveragePointsPerDriver(allDrivers));
        System.out.println("Most Successful Country: "
                + ChampionshipStatistics.findMostSuccessfulCountry(allDrivers));
        System.out.println("Total Championship Points: "
                + ChampionshipManager.getTotalChampionshipPoints());

        // --- RACE RESULTS ---
        System.out.println("\n===== RACE RESULTS =====");
        for (RallyRaceResult race : manager.getRaces()) {
            race.printResults();
        }

        // --- CAR PERFORMANCE RATINGS ---
        // shows the difference between gravel and asphalt performance formulas
        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");
        System.out.printf("Gravel Car Performance:  %.1f%n", gravelToyota.calculatePerformance());
        System.out.printf("Asphalt Car Performance: %.1f%n", asphaltToyota.calculatePerformance());
    }
}
