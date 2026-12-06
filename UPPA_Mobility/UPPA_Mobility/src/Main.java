import java.time.LocalDateTime;
import mobility.Bike;
import mobility.MobilityService;
import mobility.Rental;
import mobility.Station;
import mobility.User;

public class Main {
    public static void main(String[] args) {
        MobilityService service = new MobilityService();

        //1
        Station CampusNord = new Station("CampusNord", 20);
        Station Bibliotheque = new Station("Bibliothèque",20);

        //2
        User Alice = new User("U-1","Alice");

        //3
        Bike B104 = new Bike("B-104",true);

        //4
        CampusNord.addBike(B104);






    }
}