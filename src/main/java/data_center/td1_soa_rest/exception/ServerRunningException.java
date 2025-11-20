package data_center.td1_soa_rest.exception;


public class ServerRunningException extends RuntimeException {
    
    public ServerRunningException(String serverName) {
        super("Cannot delete server '" + serverName + "' while it is running. Please stop the server first.");
    }
    
    public ServerRunningException(String message, String serverName) {
        super(message);
    }
}