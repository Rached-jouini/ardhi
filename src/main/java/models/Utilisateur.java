package models;

public class Utilisateur {
    private int id_user;
    private String email;
    private String password;
    private String role;


    public Utilisateur() {
    }

    public Utilisateur(int id_user, String email, String password, String role) {
        this.id_user = id_user;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public Utilisateur(String role, String password, String email) {
        this.role = role;
        this.password = password;
        this.email = email;
    }


    public int getId_user() {
        return id_user;
    }
    public void setId_user(int id_user) {

        this.id_user = id_user;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "Utilisateur{" +
                "id_user=" + id_user +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
