package model;

public class BasePersonInfo {
    private String firstName;
    private String lastName;
    private int birthYear;
    private String gender;

    public BasePersonInfo(String firstName, String lastName, int birthYear, String gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthYear = birthYear;
        this.gender = gender;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public String getGender() {
        return gender;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void printInfo() {
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Birth year: " + birthYear);
        System.out.println("Gender: " + gender);
    }
}
