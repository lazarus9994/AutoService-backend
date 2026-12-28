package bg.autoservice.exception;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(String uuid) {
        super("Order with uuid " + uuid + " not found.");
    }
}
