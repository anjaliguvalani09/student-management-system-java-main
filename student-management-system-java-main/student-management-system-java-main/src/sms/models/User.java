package sms.models;

public class User {
    protected String id;
    protected String username;
    protected String passwordHash;
    protected boolean admin;

    public User() {}
    public User(String id, String username, String passwordHash, boolean admin){ this.id=id; this.username=username; this.passwordHash=passwordHash; this.admin=admin; }
    public String getId(){ return id; }
    public String getUsername(){ return username; }
    public boolean isAdmin(){ return admin; }
}
