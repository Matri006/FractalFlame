package academy.config;

import java.util.List;

public class ValidationExeption extends RuntimeException {
    private final List<String> errors;

    public ValidationExeption(String message, List<String> errors) {
        super(message);
        this.errors = errors != null ? errors : List.of(message);
    }

    public ValidationExeption(String message) {
        this(message, null);
    }

    public List<String> getErrors() {
        return this.errors;
    }

    @Override
    public String getMessage() {
        if (errors.size() == 1) {
            return super.getMessage() + ": " + errors.get(0);
        }
        StringBuilder sb = new StringBuilder(super.getMessage());
        sb.append(" (").append(errors.size()).append(" errors):");
        for (String error : errors) {
            sb.append("\n  • ").append(error);
        }
        return sb.toString();
    }
}
