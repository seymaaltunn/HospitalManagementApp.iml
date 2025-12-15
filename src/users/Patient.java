package users;

public class Patient extends AbstractUser {

    private String tcKimlikNo;

    public Patient(int userId, String name, String surname, String username, String phoneNumber) {
        super(userId, name, surname, username, phoneNumber);
        this.tcKimlikNo = "12345678900";
    }

    public Patient(String username, String password, String fullName) {
        super(0, fullName, "", username, "");
        this.tcKimlikNo = "12345678900";
    }


    public String getTcKimlikNo() {
        return this.tcKimlikNo;
    }

    public String getFullName() {
        if (this.surname == null || this.surname.isEmpty()) {
            return this.name;
        }
        return this.name + " " + this.surname;
    }

    @Override
    public void displayDashboard() {
        System.out.println("--- Hasta Paneli: " + getFullName() + " ---");
    }
}