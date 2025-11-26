package exception;

public class InsufficentFund  extends RuntimeException{
    public InsufficentFund(String message) {
        super(message);
    }
}
