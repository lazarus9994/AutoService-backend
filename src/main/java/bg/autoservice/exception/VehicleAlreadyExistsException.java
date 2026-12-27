package bg.autoservice.exception;

public class VehicleAlreadyExistsException extends RuntimeException{

    public VehicleAlreadyExistsException(String vin){
        super("Vehicle with VIN " + vin + " already exists");
    }
}
