package users;

public class Doctor extends AbstractUser {

    private String branch;
    private String workingHours;

    public Doctor(int userId, String name, String surname, String username, String phoneNumber, String branch, String workingHours) {
        super(userId, name, surname, username, phoneNumber);
        this.branch = branch;
        this.workingHours = workingHours;
    }

    public Doctor(String username, String password, String fullName, String branch) {
        super(0, fullName, "", username, "");
        this.branch = branch;
        this.workingHours = "09:00-17:00";
    }

    public String getFullName() {
        if (this.surname == null || this.surname.isEmpty()) {
            return this.name;
        }
        return this.name + " " + this.surname;
    }

    @Override
    public void displayDashboard() {
        System.out.println("--- Doktor Paneli: " + getFullName() + " ---");
    }

    public String getBranch() { return branch; }
    public String getWorkingHours() { return workingHours; }
}