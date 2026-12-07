import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import mobility.Bike;
import mobility.ElectricBike;
import mobility.MobilityService;
import mobility.Rental;
import mobility.Station;
import mobility.User;

public class Main {
    public static void main(String[] args) {
        MobilityService service = new MobilityService();

        /* ETAPE 6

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
        LocalDateTime start = LocalDateTime.of(2026,12,6,9,0);
        Rental rental = service.rentBike(alice, b104, campusNord, start);
        System.out.println("Alice Emprunte le vélo B-104 au CampusNord le 6 décembre 2026 à 9h00");
        //6
        System.out.println("Le vélo B-104 est-il toujours présent dans le Campus Nord? : " + campusNord.containsBike(b104));
        //7
        LocalDateTime end = LocalDateTime.of(2026,12,9,11,30);
        service.returnBike(rental, bibliotheque, end);
        System.out.println("Alice Retourne le vélo B-104 à la Bibliothèque le 9 décembre 2026 à 11h30");
        //8
        System.out.println("La location du vélo B-104 est-elle encore active? : " + rental.isActive());
        System.out.println("Le vélo est bien présent à la bibliothèque? : " + bibliotheque.containsBike(b104));
    
        
    
        // ETAPE 7

        // Création
        
        // Création STATION CAMPUS SUD
        Station campusSud = new Station("CampusSud", 1);
        System.out.println("Création de la Station CampusSud");
        // Création Utilisateur Bill et Kim
        User bill = new User("U-1","Bill");
        User kim = new User("U-2","Kim");
        System.out.println("Création de l'utilisateur Bill");
        // Création vélo b-1 et b-2
        Bike b1 = new Bike("B-1",true);
        Bike b2 = new Bike("B-2",true);
        System.out.println("Création des vélos B-1 et B-2 : tout deux disponibles\n");

        //test 1
        try {
        campusSud.addBike(b1);
        System.out.println("Le vélo b1 a été ajouté");
        System.out.println("La station CampusSud est-elle pleine ? : " + campusSud.isFull());
        campusSud.addBike(b2);
        System.out.println("Le vélo b2 a été ajouté");
        System.out.println("ERREUR DU TEST 1");
        }
        catch(IllegalStateException | IllegalArgumentException e) {
            System.out.println("Test1 réussi, l'erreur est la suivante :" + e.getMessage());
            System.out.println("Opération Refusée");
        }

        //
        System.out.println();
        //

        //test 2
        LocalDateTime start1 = LocalDateTime.of(2026,12,6,9,0);
        Rental rental1 = service.rentBike(bill, b1, campusSud, start1);
        LocalDateTime start2 = LocalDateTime.of(2026,12,7,10,0);
        try{
        Rental rental2 = service.rentBike(kim, b1, campusSud, start2);
        System.out.println("ERREUR DU TEST 2");
        }
        catch(IllegalStateException | IllegalArgumentException e) {
            System.out.println("Test2 réussi, l'erreur est la suivante : " + e.getMessage());
            System.out.println("Opération Refusée");
        }
        
        //
        System.out.println();
        //

        //test 3
        LocalDateTime end1 = LocalDateTime.of(2026,12,5,10,0);
        try{
        service.returnBike(rental1, campusSud, end1);
        System.out.println("ERREUR DU TEST 3");
        }
        catch(IllegalStateException | IllegalArgumentException e) {
            System.out.println("Test3 réussi, l'erreur est la suivante : " + e.getMessage());
            System.out.println("La location est-elle encore active? : " + rental1.isActive());
            service.returnBike(rental1,campusSud,LocalDateTime.of(2026,12,6,10,0));
        }

        //
        System.out.println();
        //

        //test 4
        LocalDateTime end2 = LocalDateTime.of(2026,12,7,11,0);
        Station campusOuest = new Station("CampusOuest", 1);
        campusOuest.addBike(b2);
        Rental rental2 = service.rentBike(kim, b2, campusOuest, start2);
        try{
        service.returnBike(rental2, campusSud, end2);
        System.out.println("ERREUR DU TEST 4");
        }
        catch(IllegalStateException | IllegalArgumentException e) {
            System.out.println("Test4 réussi, l'erreur est la suivante : " + e.getMessage());
            System.out.println("La location est-elle encore active? : " + rental2.isActive());
            System.out.println("Le vélo a t'il été ajouté dans la Station campusSud : " + campusSud.containsBike(b2));
        }
        */


        //TP2 
        //Etape 5 TP2
        Bike b1 = new Bike("B-104",true);
        Bike b2 = new ElectricBike("EB-201", 50);
        Bike b3 = new ElectricBike("EB-202", 5);
        Bike b4 = new ElectricBike("EB-203", 10);
        
        //Etape 7.2 TP2
        //test E-velo 50% et 10%
        Station campusNord = new Station("CampusNord", 20);
        Station bibliotheque = new Station("Bibliothèque",20);
        System.out.println("Création des Stations CampusNord et Bibliothèque");

        User alice = new User("U-1","Alice");
        System.out.println("Création de l'utilisateur Alice");

        User bob = new User("U-2","Bob");
        System.out.println("Création de l'utilisateur Bob");


        
        //liste de vélo et vélo electrique test la disponibilité 
        

        List<Bike> bikes = List.of(b1, b2, b3, b4); //faire liste de la station avec les vélos dans cette meme station !!!! CORRIGE !!!!
        for (Bike b : bikes) {
            System.out.println(b.getId() + " : " + b.canBeRented());
        }
       //FAUX



        // 7.3 TP2

        campusNord.addBike(b3);
        System.out.println("Vélo EB-202 ajouté à la station CampusNord");

        LocalDateTime start1 = LocalDateTime.of(2026,12,07,3,28);
        Rental rental1 = null;
        try{
            rental1 = service.rentBike(alice, b3, campusNord, start1);
            System.out.println("ERREUR DU TEST 7.3");

        }
        catch(IllegalStateException e){
            System.out.println("7.3 refusé : " + e.getMessage());
            System.out.println("Location active : " + (rental1 != null));
            System.out.println("Le velo reste dans la station : " + campusNord.containsBike(b3));
            System.out.println("Le velo est il disponible : " + b3.isAvailable());

        }

        //7.4

        campusNord.addBike(b2);
        System.out.println("Vélo EB-201 ajouté à la station CampusNord");
        LocalDateTime start2 = LocalDateTime.of(2026,12,07,3,28);
        Rental rental2 = service.rentBike(alice, b2, campusNord, start2);
        Rental rental3 = null;

        try{
            rental3 = service.rentBike(bob, b2, campusNord, start2);
            System.out.println("ERREUR DU TEST 7.4 ");
        }
        catch(IllegalStateException e){
            System.out.println("7.4 refusé : " + e.getMessage());
            System.out.println("Le vélo a t il quand même créé ? " + (rental3 != null));
        }



        //TP3
        











    }
}