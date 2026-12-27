package bg.autoservice.exception;

public class VehicleNotFoundException extends RuntimeException{

    public VehicleNotFoundException(String vin){
        super("Vehicle not found with VIN: " + vin);
    }
}
