package bg.autoservice.exception;

public class ServiceWorkNotFoundException extends RuntimeException {


    public ServiceWorkNotFoundException(String workId) {
        super("ServiceWork with id " + workId + " not found");
    }
}
