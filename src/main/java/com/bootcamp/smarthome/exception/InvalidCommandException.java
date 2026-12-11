package com.bootcamp.smarthome.exception;

public class InvalidCommandException extends HomeAutomationException{

    public InvalidCommandException(String command, String reason) {
        this(null, command, reason);
    }

    public InvalidCommandException (String deviceId, String command, String reason){
        super(formatMessage(deviceId, command, reason));
    }

    private static String formatMessage(String deviceId, String command, String reason){
        StringBuilder sb = new StringBuilder("Invalid command");
        if (command != null && !command.isBlank()) {
            sb.append(" '").append(command).append("'");
        }
        if (deviceId != null && !deviceId.isBlank()) {
            sb.append(" for device '").append(deviceId).append("'");
        }
        if (reason != null && !reason.isBlank()) {
            sb.append(": ").append(reason);
        }
        return sb.toString();
    }
}