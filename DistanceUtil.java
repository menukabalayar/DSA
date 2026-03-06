public class DistanceUtil {

    public static double distance(TouristSpot a, TouristSpot b) {
        double dx = a.latitude - b.latitude;
        double dy = a.longitude - b.longitude;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
