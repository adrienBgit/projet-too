package mobility.domaine;

import java.util.ArrayList;
import java.util.List;

public class Station{
	private String NomStation;
	private int CapaciteMax;
	private List<Bike> bikes = new ArrayList<>();

	//Constructeur
	public Station(String NomStation, int CapaciteMax){
		this.NomStation = NomStation;
		this.CapaciteMax = CapaciteMax;
		this.bikes = new ArrayList<>();
	}

	//Getter
	public String getName() {
		return this.NomStation;
	}

	public int getCapacity() {
		return this.CapaciteMax;
	}
	
	public List<Bike> getListeBike() {
		return List.copyOf(bikes);
	}
	//Méthodes

	//vérifie si la Station est pleine
	public boolean isFull(){
		return this.bikes.size() >= this.CapaciteMax;
	}
	//Ajoute un vélo dans une station
	public void addBike(Bike bike) {
		if(bike == null) {
			throw new IllegalArgumentException("Le vélo ne peut être nul");
		}
		if(this.isFull()){
			throw new IllegalStateException("Station is full");	
		}
		this.bikes.add(bike);
	}
	//Enlève un vélo d'une Station
	public void removeBike(Bike bike) {
		this.bikes.remove(bike);
	}
	//Vérifie si un certain vélo est dans une certaine Station
	public boolean containsBike(Bike bike) {
		return this.bikes.contains(bike);
	}
}