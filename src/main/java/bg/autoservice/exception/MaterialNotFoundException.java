package bg.autoservice.exception;

public class MaterialNotFoundException extends RuntimeException {
    public MaterialNotFoundException(String materialId) {
        super("Material with id " + materialId + " not found");
    }
}
