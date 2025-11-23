import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MBTA {
    static Map<String, List<String>> lines;

    // Static block to initialize
    static {
        lines = Map.of(
                "Red", List.of("South Station", "Park Street", "Kendall", "Central",
                        "Harvard", "Porter", "Davis", "Alewife"),
                "Green", List.of("Government Center", "Park Street", "Boylston", "Arlington",
                        "Copley", "Hynes", "Kenmore"),
                "Orange", List.of("North Station", "Haymarket", "Park Street", "State",
                        "Downtown Crossing", "Chinatown", "Back Bay", "Forest Hills")
        );
    }


    public static int stopsBetweenStations(String startLine , String startStation , String endLine , String endStation ){
        List<String> startLineStops = lines.get(startLine);
        List<String> endLineStops = lines.get(endLine);
        if (startLine.equals(endLine)) {
            return Math.abs(startLineStops.indexOf(startStation)
                    - startLineStops.indexOf(endStation));
        } else {
            int startToPark = Math.abs(startLineStops.indexOf(startStation)
                    - startLineStops.indexOf("Park Street"));
            int endToPark = Math.abs(endLineStops.indexOf(endStation)
                    - endLineStops.indexOf("Park Street"));
            return startToPark + endToPark;
        }


    }
}
