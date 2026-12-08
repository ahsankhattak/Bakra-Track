public final class Goat extends Animal implements Careable, Sellable {
    private String breed;
    private boolean vaccinated;
    private GoatStatus status;

    private static int totalGoats = 0;

    public Goat(String tag, String breed, int age, double weight) throws InvalidDataException {
        super(tag, age, weight);
        if (breed == null || breed.trim().isEmpty()) {
            throw new InvalidDataException("Breed cannot be empty.");
        }
        this.breed = breed.trim();
        this.vaccinated = false;
        this.status = GoatStatus.AVAILABLE;
        totalGoats++;
    }

    @Override
    public void feed(double kg) throws InvalidDataException {
        if (status == GoatStatus.SOLD) {
            throw new InvalidDataException("Cannot feed a sold goat.");
        }
        if (kg <= 0 || kg > MAX_FEED) {
            throw new InvalidDataException("Feed must be between 1 and " + MAX_FEED + " kg.");
        }
        addWeight(kg * 0.1);
    }

    public void feed() throws InvalidDataException {
        feed(2.0);
    }

    @Override
    public void vaccinate() {
        vaccinated = true;
    }

    @Override
    public double calculatePrice() {
        return getWeight() * PRICE_PER_KG;
    }

    public String getBreed() { return breed; }
    public boolean isVaccinated() { return vaccinated; }
    public GoatStatus getStatus() { return status; }
    public boolean isSold() { return status == GoatStatus.SOLD; }
    public void setVaccinated(boolean vaccinated) { this.vaccinated = vaccinated; }
    public void setStatus(GoatStatus status) { this.status = status; }

    public static int getTotalGoats() {
        return totalGoats;
    }

    public String toFileLine() {
        return getTag() + "," + breed + "," + getAge() + "," + getWeight() + "," + vaccinated + "," + status.name();
    }
}
