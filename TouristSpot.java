import java.util.List;

public class TouristSpot {
    String name;
    double latitude;
    double longitude;
    int entryFee;
    int openTime;
    int closeTime;
    List<String> tags;

    public TouristSpot(String name, double latitude, double longitude,
                       int entryFee, int openTime, int closeTime, List<String> tags) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.entryFee = entryFee;
        this.openTime = openTime;
        this.closeTime = closeTime;
        this.tags = tags;
    }
}
