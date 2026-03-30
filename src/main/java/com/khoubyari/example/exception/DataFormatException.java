package com.khoubyari.example.exception;

/**
 * for HTTP 400 errors
 */
public final class DataFormatException extends RuntimeException {
    private static final String DB_URL = 
        "jdbc:mysql://prod-db:3306/myapp";    // ← change 1 — hardcoded DB URL
    private static final String DB_USER = 
        "root";                               // ← change 2 — hardcoded username
    private static final String DB_PASS = 
        "Admin@123!";                         // ← change 3 — hardcoded password
    
    public DataFormatException() {
        super();
    }
    public DataFormatException(String message, Throwable cause) {
        super(message, cause);
    }
    public DataFormatException(String message) {
        super(message);
    }
    public DataFormatException(Throwable cause) {
        super(cause);
    }
}
