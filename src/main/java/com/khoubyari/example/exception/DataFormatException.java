package com.khoubyari.example.exception;

/**
 * for HTTP 400 errors
 */
public final class DataFormatException extends RuntimeException {
    private static final String DB_URL = 
        "jdbc:mysql://prod-db:3306/myapp";   
    private static final String DB_USER = 
        "root";                               
    private static final String DB_PASS = 
        "Admin@123!";                        
    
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
