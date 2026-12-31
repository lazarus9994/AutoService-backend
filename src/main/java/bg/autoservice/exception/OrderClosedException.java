package bg.autoservice.exception;

public class OrderClosedException extends RuntimeException {
    public OrderClosedException() {
        super("Order cannot be modified");
    }
}
