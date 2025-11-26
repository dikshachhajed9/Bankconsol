package exception;

import java.util.function.Supplier;

public class ValidationExcepation extends  RuntimeException {
    public ValidationExcepation(String message) {
        super(message);

    }
}
