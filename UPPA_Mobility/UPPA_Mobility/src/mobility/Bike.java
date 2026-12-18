package mobility;

public class Bike{
	private String id_Bike;
	private Boolean Dispo;
	

	//Constructeur
	public Bike(String id_Bike, Boolean Dispo){
		this.id_Bike = id_Bike;
		this.Dispo = Dispo;
		
	}

	//Getter
	public String getId() {
		return this.id_Bike;
	}

	public Boolean isAvailable() {
		return this.Dispo;
	}


	//Setter
	public void setAvailable(boolean available) {
        this.Dispo = available;
    }

	//Methodes 
	public final boolean canBeRented() {
    	if(!Boolean.TRUE.equals(isAvailable())){
			return false;
		}
		return canBeRentedSpecific();
	}

	protected boolean canBeRentedSpecific(){
		return true;
	}
}