package start.diliveryshop.model.User.DTO;

public class UserResponceDTO {
    private int id;
    private String username;
    private int age;
    private String email;
    private String adress;
    private String phoneNumber;

    public UserResponceDTO(int id, String username, int age, String email, String adress, String phoneNumber) {
        this.id = id;
        this.username = username;
        this.age = age;
        this.email = email;
        this.adress = adress;
        this.phoneNumber = phoneNumber;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAdress() {
        return adress;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
