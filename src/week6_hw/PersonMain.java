package week6_hw;

public class PersonMain {
    public static void main(String[] args) {
        // Creating an object of Person class
        Person person = new Person();

        // Test 1
        person.setFirstName(""); // firstName is empty
        person.setLastName("");  // lastName is empty
        person.setAge(10);

        System.out.println("fullName= " + person.getFullName());
        System.out.println("teen= " + person.isTeen());

        // Test 2
        person.setFirstName("John"); // firstName is John
        person.setAge(18);

        System.out.println("fullName= " + person.getFullName());
        System.out.println("teen= " + person.isTeen());

        // Test 3
        person.setLastName("Smith"); // lastName is Smith
        System.out.println("fullName= " + person.getFullName());
    }
}

// Separate class with logic methods
class Person {
    // Instance variables
    private String firstName;
    private String lastName;
    private int age;

    // Getter methods
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    // Setter methods
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAge(int age) {
        if (age < 0 || age > 100) {
            this.age = 0;
        } else {
            this.age = age;
        }
    }

    // Method to check if person is a teen
    public boolean isTeen() {
        return (age > 12 && age < 20);
    }

    // Method to return full name
    public String getFullName() {
        if (firstName.isEmpty() && lastName.isEmpty()) {
            return "";
        } else if (firstName.isEmpty()) {
            return lastName;
        } else if (lastName.isEmpty()) {
            return firstName;
        } else {
            return firstName + " " + lastName;
        }
    }
}


