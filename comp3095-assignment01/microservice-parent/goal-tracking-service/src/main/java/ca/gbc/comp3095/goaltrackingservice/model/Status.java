package ca.gbc.comp3095.goaltrackingservice.model;

public enum Status {
    ACTIVE("Active"),
    INACTIVE("Inactive"),
    COMPLETED("Completed"),;

    private final String value;

    Status(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
