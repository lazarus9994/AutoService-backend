package bg.autoservice.exception;

import java.util.UUID;

public class CustomerNotFoundException extends RuntimeException{

    public CustomerNotFoundException(String fullName){
        super("Customer with name " + fullName + " not found");
    }

    public CustomerNotFoundException(UUID uuid){
        super("Customer with UUID " + uuid + " not found");
    }
}
