package semestr1.practice10;

public class AmphibiousRescueDrone implements Flyable, Swimmable, GpsTrackable{
    private String name;
    private double maxAltitude;
    private double maxDepth;
    private double latitude;
    private double longitude;
    public AmphibiousRescueDrone(String name, double maxAltitude, double maxDepth,
                                 double latitude, double longitude) {
        this.name = name;
        this.maxAltitude = maxAltitude;
        this.maxDepth = maxDepth;
        this.latitude = latitude;
        this.longitude = longitude;
    }
    @Override
    public void takeOff(){
        System.out.println(name + "Злітає");
    }
    @Override
    public double getMaxAltitude() {
        return maxAltitude;
    }
    @Override
    public void dive(double depthMeters) {
        if (depthMeters > maxDepth) {
            System.out.println(name + " не може пірнути на " + depthMeters
                    + " м, максимум " + maxDepth + " м");
        } else {
            System.out.println(name + " пірнає на " + depthMeters + " м");
        }
    }
    @Override
    public double getMaxDepth() {
        return maxDepth;
    }
    @Override
    public String getCoordinates() {
        return latitude + ", " + longitude;
    }
}