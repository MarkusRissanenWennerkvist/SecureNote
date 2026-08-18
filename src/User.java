public class User {

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public int getId() {
        return id;
    }

    private int id;
    private String username;
    private String password;
    private String role;

public User(String username, String password) {
    this.username = username;
    this.password = password;
}

}
