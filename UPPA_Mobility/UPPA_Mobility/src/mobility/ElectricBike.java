package mobility;

public class ElectricBike extends Bike { // extends pour l'heritage 
    private int batteryLevel;

    public ElectricBike(String id, int batteryLevel) { //Constructeur 
        super(id, true);  // super obligatoire 
        if (batteryLevel < 0 || batteryLevel > 100) {
            throw new IllegalArgumentException("Invalid battery level");
        }
        this.batteryLevel = batteryLevel;
    }
    //getter
    public int getBatteryLevel() { return batteryLevel; }

    //Methodes
    @Override
    protected  boolean canBeRentedSpecific() {
        return super.canBeRentedSpecific() && batteryLevel >= 10;
    }
}