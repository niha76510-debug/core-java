public class Train {
    public static void main(String[] args) {

        int trainNumber = 12627;
        String trainName = "Karnataka Express";
        String sourceStation = "Bengaluru";
        String destinationStation = "New Delhi";
        double ticketPrice = 1850.50;
        boolean isExpressTrain = true;
        char trainGrade = 'A';
        long engineNumber = 5678901234L;
        float journeyDistance = 2367.5f;
        short totalCoaches = 24;
        byte platformNumber = 5;
        String coachType = "AC 3 Tier";
        String railwayZone = "South Western Railway";
        int totalSeats = 1400;
        String departureTime = "19:20";
        String arrivalTime = "06:10";
        boolean pantryAvailable = true;
        String trainType = "Superfast";
        double punctualityRating = 4.7;
        int passengersBooked = 1325;

        System.out.println("Before Reinitialize");

        System.out.println("Train Number " + trainNumber);
        System.out.println("Train Name " + trainName);
        System.out.println("Source Station " + sourceStation);
        System.out.println("Destination Station " + destinationStation);
        System.out.println("Ticket Price " + ticketPrice);
        System.out.println("Express Train " + isExpressTrain);
        System.out.println("Train Grade " + trainGrade);
        System.out.println("Engine Number " + engineNumber);
        System.out.println("Journey Distance " + journeyDistance);
        System.out.println("Total Coaches " + totalCoaches);
        System.out.println("Platform Number " + platformNumber);
        System.out.println("Coach Type " + coachType);
        System.out.println("Railway Zone " + railwayZone);
        System.out.println("Total Seats " + totalSeats);
        System.out.println("Departure Time " + departureTime);
        System.out.println("Arrival Time " + arrivalTime);
        System.out.println("Pantry Available " + pantryAvailable);
        System.out.println("Train Type " + trainType);
        System.out.println("Punctuality Rating " + punctualityRating);
        System.out.println("Passengers Booked " + passengersBooked);

        trainNumber = 16591;
        trainName = "Hampi Express";
        sourceStation = "Mysuru";
        destinationStation = "Hubballi";
        ticketPrice = 650.75;
        isExpressTrain = false;
        trainGrade = 'B';
        engineNumber = 9988776655L;
        journeyDistance = 530.8f;
        totalCoaches = 18;
        platformNumber = 3;
        coachType = "Sleeper";
        railwayZone = "South Western Railway";
        totalSeats = 950;
        departureTime = "21:00";
        arrivalTime = "07:30";
        pantryAvailable = false;
        trainType = "Express";
        punctualityRating = 4.3;
        passengersBooked = 880;

        System.out.println("\nAfter Reinitialize");

        System.out.println("Train Number " + trainNumber);
        System.out.println("Train Name " + trainName);
        System.out.println("Source Station " + sourceStation);
        System.out.println("Destination Station " + destinationStation);
        System.out.println("Ticket Price " + ticketPrice);
        System.out.println("Express Train " + isExpressTrain);
        System.out.println("Train Grade " + trainGrade);
        System.out.println("Engine Number " + engineNumber);
        System.out.println("Journey Distance " + journeyDistance);
        System.out.println("Total Coaches " + totalCoaches);
        System.out.println("Platform Number " + platformNumber);
        System.out.println("Coach Type " + coachType);
        System.out.println("Railway Zone " + railwayZone);
        System.out.println("Total Seats " + totalSeats);
        System.out.println("Departure Time " + departureTime);
        System.out.println("Arrival Time " + arrivalTime);
        System.out.println("Pantry Available " + pantryAvailable);
        System.out.println("Train Type " + trainType);
        System.out.println("Punctuality Rating " + punctualityRating);
        System.out.println("Passengers Booked " + passengersBooked);
    }
}