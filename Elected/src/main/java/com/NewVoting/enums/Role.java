package com.NewVoting.enums;

public enum Role {
    ROLE_USER("USER"),
    ROLE_ADMIN("ADMIN"),
    ROLE_MODERATOR("MODERATOR"); // Example of additional role

    private final String displayName;

    Role(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static Role fromString(String text) {
        if (text == null || text.trim().isEmpty()) {
            return ROLE_USER; // Default role if none specified
        }

        // Try to match by enum name (ROLE_XXX)
        try {
            return Role.valueOf(text.toUpperCase());
        } catch (IllegalArgumentException e1) {
            // If not found by enum name, try to match by display name
            for (Role role : Role.values()) {
                if (role.displayName.equalsIgnoreCase(text)) {
                    return role;
                }
            }
            throw new IllegalArgumentException("No role found for value: " + text);
        }
    }

    public static boolean isValid(String roleName) {
        if (roleName == null || roleName.trim().isEmpty()) {
            return false;
        }
        try {
            fromString(roleName);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public static String getAvailableRoles() {
        StringBuilder sb = new StringBuilder();
        for (Role role : Role.values()) {
            sb.append(role.name()).append(" (").append(role.displayName).append("), ");
        }
        return sb.substring(0, sb.length() - 2); // Remove last comma and space
    }
}