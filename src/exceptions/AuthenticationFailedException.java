package exceptions;

public class AuthenticationFailedException extends Exception {
    public AuthenticationFailedException(String msg) { super(msg); }
}