package model;

public class User {
    private String username;
    private AccessLevel accessLevel;

    public User(String username, AccessLevel accessLevel) {
        this.username = username;
        this.accessLevel = accessLevel;
    }

    public String getUsername() { return username; }
    public AccessLevel getAccessLevel() { return accessLevel; }

    @Override
    public String toString() {
        return username + "(" + accessLevel + ")";
    }
}