public class User {
    private String userId;
    private String name;
    private String address;
    private String phoneNumber;
    private String password;
    private Account account;

    public User(String userId, String name, String address, String phoneNumber, String password, Account account) {
        this.userId = userId;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.password = password;
        this.account = account;
    }

    // Getters and Setters
    public String getUserId() { return userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getPassword() { return password; }
    public Account getAccount() { return account; }
}
