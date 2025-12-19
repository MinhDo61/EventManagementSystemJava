import java.time.LocalDate;

public class Person {
    private String id;
    private String fullName;
    private LocalDate dob;
    private String contactInfo;

    public Person(String id, String fullName, LocalDate dob, String contactInfo) {
        this.id = id;
        this.fullName = fullName;
        this.dob = dob;
        this.contactInfo = contactInfo;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public LocalDate getDob() {
        return dob;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    // Setters
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    @Override
    public String toString() {
        return id + "," + fullName + "," + dob + "," + contactInfo;
    }
}
