package minisocialnetworksystem;

public class User {
 private final int id;
 private String name;
 private String email;

    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name != null && !name.trim().isEmpty()){
        this.name = name;
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if(email != null && !email.trim().isEmpty() && email.contains("@gmail.com")){
        this.email = email;
        }
    }

    public int getId() {
        return id;
    }

    public String dataOfUser() {
        return "User{" + "id=" + id + ", name=" + name + ", email=" + email + '}';
    }
 
}
