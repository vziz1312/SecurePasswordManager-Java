package vziz.passwordmanager;

public class Account {

    private String website;
    private String username;
    private String email;
    private String encryptedPassword;

    public Account(String website, String username, String email, String encryptedPassword) {
        this.website = website;
        this.username = username;
        this.email = email;
        this.encryptedPassword = encryptedPassword;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEncryptedPassword() {
        return encryptedPassword;
    }

    public void setEncryptedPassword(String encryptedPassword) {
        this.encryptedPassword = encryptedPassword;
    }

    @Override
    public String toString() {
        return "Website: " + website + " | Username: " + username + " | Email: " + email + " | Password: ****";
    }
}

