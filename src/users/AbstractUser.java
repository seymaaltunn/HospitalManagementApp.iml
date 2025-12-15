package users;

public abstract class AbstractUser {

    protected int userId;
    protected String name;
    protected String surname;
    protected String username;
    protected String phoneNumber;

    public AbstractUser(int userId, String name, String surname, String username, String phoneNumber) {
        this.userId = userId;
        this.name = name;
        this.surname = surname;
        this.username = username;
        this.phoneNumber = phoneNumber;
    }

    public abstract void displayDashboard();

    public boolean updateContactInfo(String newPhoneNumber) {
        this.phoneNumber = newPhoneNumber;
        System.out.println(this.username + " kullanıcısının iletişim bilgileri güncellendi.");
        return true;
    }

    public final boolean changePassword(String oldPass, String newPass) {
        System.out.println(this.username + " kullanıcısı şifre değiştirdi.");
        return true;
    }

    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getSurname() { return surname; }
}