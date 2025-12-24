package co.istad.exception;

import javax.management.openmbean.InvalidKeyException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Practice {

    public static void main(String[] args) {

        // Example map with an extra key "data2"
        Map<String, Object> map = new HashMap<>();
        map.put("data", "My Data");
        map.put("status", true);
        map.put("message", "Data is retrieved successfully");
        map.put("timestamp", LocalDateTime.now());


        try {
            validate(map);
            System.out.println("Map is valid!");
            System.out.println(map);
        } catch (InvalidKeyException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void validate(Map<String, Object> map) throws InvalidKeyException {

        Set<String> requiredKeys = Set.of("data", "status", "message", "timestamp");


        StringBuilder missingKeys = new StringBuilder();
        for (String key : requiredKeys) {
            if (!map.containsKey(key)) {
                missingKeys.append(key).append(", ");
            }
        }


        StringBuilder extraKeys = new StringBuilder();
        for (String key : map.keySet()) {
            if (!requiredKeys.contains(key)) {
                extraKeys.append(key).append(", ");
            }
        }


        StringBuilder errorMsg = new StringBuilder();
        if (missingKeys.length() > 0) {
            missingKeys.setLength(missingKeys.length() - 2);
            errorMsg.append("Missing keys: ").append(missingKeys);
        }
        if (extraKeys.length() > 0) {
            extraKeys.setLength(extraKeys.length() - 2);
            if (errorMsg.length() > 0) errorMsg.append("; ");
            errorMsg.append("Extra keys: ").append(extraKeys);
        }

        if (errorMsg.length() > 0) {
            throw new InvalidKeyException(errorMsg.toString());
        }
    }
}
