public abstract class Animal {
    private String tag;
    private int age;
    private double weight;

    public Animal(String tag, int age, double weight) throws InvalidDataException {
        if (tag == null || tag.trim().isEmpty()) {
            throw new InvalidDataException("Tag cannot be empty.");
        }
        if (age <= 0 || age > 200) {
            throw new InvalidDataException("Age must be between 1 and 200 months.");
        }
        if (weight <= 0 || weight > 150) {
            throw new InvalidDataException("Weight must be between 1 and 150 kg.");
        }
        this.tag = tag.trim().toUpperCase();
        this.age = age;
        this.weight = weight;
    }

    public abstract double calculatePrice();

    protected void addWeight(double extra) {
        this.weight = Math.round((this.weight + extra) * 10.0) / 10.0;
    }

    public final String getTag() { return tag; }
    public int getAge() { return age; }
    public double getWeight() { return weight; }
}
