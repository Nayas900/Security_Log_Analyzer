package com.security.log_service.Model;

public class SecurityLog {

    private String username;
    private String action;
    private String ipAddress;
    private String timestamp;

    public SecurityLog(String username, String action, String ipAddress, String timestamp) {
        this.username = username;
        this.action = action;
        this.ipAddress = ipAddress;
        this.timestamp = timestamp;
    }

    public String toString() {
        return "User=" + username +
                ", Action=" + action +
                ", IP=" + ipAddress +
                ", Time=" + timestamp;
    }
}
