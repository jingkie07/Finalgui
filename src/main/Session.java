package main;

public class Session {

    private static Session instance;

    private int id; 
    private String name;
    private String email;
    private String phone; // GIDUGANG KINI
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
    
    // GIDUGANG PARA SA PHONE
    public void setPhone(String phone) { this.phone = phone; }

    public void setU_status(String u_status) { this.u_status = u_status; }

    public void setU_role(String u_role) { this.u_role = u_role; }

    public void setProfileImage(String profileImagePath) { this.profileImagePath = profileImagePath; }

    public void setFname(String newName) {
        this.name = newName; 
    }

    // --- GETTERS ---
    public int getId() { return this.id; }

    public String getName() { return name; }

    public String getEmail() { return email; }
    
    // GIDUGANG PARA SA PHONE
    public String getPhone() { return phone; }

    public String getU_status() { return u_status; }

    public String getU_role() { return u_role; }

    public String getProfileImage() { return profileImagePath; }

    /** * ADDED METHODS TO FIX RECEIPT ERROR
     * These allow you to call getFname() and getLname() 
     */
    public String getFname() {
        return name; // Returns the name stored in the session
    }

    public String getLname() {
        return ""; // Returns an empty string since there is no separate last name variable
    }

    // LOGOUT
    public void clear() {
        instance = null;
    }
}