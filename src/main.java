public class main {
    public static void main(String[] args) {
        MBTA M = new MBTA();
        System.out.println( M.stopsBetweenStations("Red", "Alewife", "Red", "Alewife"));
        System.out.println(M.stopsBetweenStations("Red", "Alewife", "Red", "South Station"));
        System.out.println(M.stopsBetweenStations("Red", "South Station", "Green", "Kenmore"));




    }
}
