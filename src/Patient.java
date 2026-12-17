//680610749 Taichak Chaiprakarn
public class Patient {
    private int id;             // patient's ID
    private String name;        // patient's full name
    private int birthYear;      // patient's year of birth (CE)
    private double height;      // patient's height in centimeters
    private double weight;      // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group
    private String phoneNumber; // patient's phone number

    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        this.id = id;
        this.name = name;
        if (birthYear <= 2026)
            this.birthYear = birthYear;
        else
            this.birthYear = 2000;
        if (30 <= height && height <= 300)
            this.height = height;
        else
            this.height = 160;
        if (0.5 <= weight && weight <= 500)
            this.weight = weight;
        else
            this.weight = 60;
        this.bloodGroup = bloodGroup;
        this.phoneNumber = phoneNumber;
    }

    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    public Patient() {
        this(999, "Unknown", 2026, 160, 60, "Unknown", "Unknown");
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getBirthYear() {
        return birthYear;
    }
    public double getHeight() {
        return height;
    }
    public double getWeight() {
        return weight;
    }
    public String getBloodGroup() {
        return bloodGroup;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getAge(int currentYear) {
        // verify currentYear
        if (currentYear > 0 && currentYear >= birthYear)
            return currentYear - birthYear;
        return -1;
    }

    // BMI = weight (kg) / (height (m))^2
    public double getBMI() {
        double heightInMeters = height / 100;
        return weight / (heightInMeters * heightInMeters);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight;
    }
}