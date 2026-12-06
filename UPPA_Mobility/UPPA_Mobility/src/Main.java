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
        Station campusNord = new Station("CampusNord", 20);
        Station bibliotheque = new Station("Bibliothèque",20);
        System.out.println("Création des Stations CampusNord et Bibliothèque");
        //2
        User alice = new User("U-1","Alice");
        System.out.println("Création de l'utilisateur Alice");
        //3
        Bike b104 = new Bike("B-104",true);
        System.out.println("Création du vélo B-104 : disponible");
        //4
        campusNord.addBike(b104);
        System.out.println("Vélo B-104 ajouté à la station CampusNord");
        //5
        Rental rental = service.rentBike(alice, b104, campusNord, LocalDateTime.of(2026,12,6,9,0));
        System.out.println("Alice Emprunte le vélo B-104 au CampusNord le 6 décembre 2026 à 9h00");
        //6
        System.out.println("Le vélo B-104 est-il toujours présent dans le Campus Nord? : " + campusNord.containsBike(b104));


    }
}