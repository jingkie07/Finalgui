package main;

public class Session {

    private static Session instance;

    private int id; 
    private String name;
    private String email;
    private String u_status;
    private String u_role;
    private String profileImagePath; 

    private Session() {}

    public static Session getInstance() {
        if (instance == null) {
            instance = new Session();
        }
        return instance;
    }

    // --- SETTERS ---
    public void setId(int id) { this.id = id; }

    public void setName(String name) { this.name = name; }

    public void setEmail(String email) { this.email = email; }

    public void setU_status(String u_status) { this.u_status = u_status; }

    public void setU_role(String u_role) { this.u_role = u_role; }

    public void setProfileImage(String profileImagePath) { this.profileImagePath = profileImagePath; }

    // Gidugang nato ni para dili na mo-error imong editprofile window
    public void setFname(String newName) {
        this.name = newName; 
    }

    // --- GETTERS ---
    public int getId() { return this.id; }

    public String getName() { return name; }

    public String getEmail() { return email; }

    public String getU_status() { return u_status; }

    public String getU_role() { return u_role; }

    public String getProfileImage() { return profileImagePath; }

    // LOGOUT
    public void clear() {
        instance = null;
    }
}