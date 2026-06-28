import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Itinerary.Builder builder = new Itinerary.Builder();
        Itinerary itinerary = builder.setTravelName("John Doe")
            .setStartDate(LocalDate.of(2026, 1, 1))
            .setEndDate(LocalDate.of(2026, 1, 10))
            .setOrigin("New York")
            .setDestination("Los Angeles")
            .build();
        System.out.println(itinerary.toString());
    }
}
