import java.time.LocalDate;

public class Itinerary {
    private String travlerName;
    private LocalDate startDate;
    private LocalDate endDate;
    private String origin;
    private String destination;

    public Itinerary(Builder builder) {
        this.travlerName = builder.getTravelName();
        this.startDate = builder.getStartDate();
        this.endDate = builder.getEndDate();
        this.origin = builder.getOrigin();
        this.destination = builder.getDestination();
    } 

    static class Builder {
        private String travelName;
        private LocalDate startDate;
        private LocalDate endDate;
        private String origin;
        private String destination;
    
        public Builder() {}
    
        public Builder setTravelName(String travelName) {
            this.travelName = travelName;
            return this;
        }
    
        public Builder setStartDate(LocalDate startDate) {
            this.startDate = startDate;
            return this;
        }
    
        public  Builder setEndDate(LocalDate endDate) {
            this.endDate = endDate;
            return this;
        }
    
        public Builder setOrigin(String origin) {
            this.origin = origin;
            return this;
        }
    
        public Builder setDestination(String destination) {
            this.destination = destination;
            return this;
        }
    
        public String getTravelName() {
            return travelName;
        }
    
        public LocalDate getStartDate() {
            return startDate;
        }
    
        public LocalDate getEndDate() {
            return endDate;
        }
    
        public String getOrigin() {
            return origin;
        }
    
        public String getDestination() {
            return destination;
        }
    
        public Itinerary build() {
            return new Itinerary(this);
        }
    }
     

    @Override
    public String toString() {
        return "Itinerary{" +
                "travlerName='" + travlerName + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", origin='" + origin + '\'' +
                ", destination='" + destination + '\'' +
                '}';
    }
};
