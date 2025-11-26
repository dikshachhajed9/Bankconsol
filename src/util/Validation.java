package util;

import exception.ValidationExcepation;

public interface Validation<String> {
    void validate(String value) throws ValidationExcepation;
}
