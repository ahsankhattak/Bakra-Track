import java.io.*;
import java.util.ArrayList;

public class Farmer {
    private ArrayList<Goat> goats = new ArrayList<>();
    private ArrayList<Sale> sales = new ArrayList<>();

    public void addGoat(Goat goat) throws InvalidDataException {
        if (findGoat(goat.getTag()) != null) {
            throw new InvalidDataException("Tag " + goat.getTag() + " already exists.");
        }
        goats.add(goat);
    }

    public Goat findGoat(String tag) {
        for (Goat g : goats) {
            if (g.getTag().equalsIgnoreCase(tag)) {
                return g;
            }
        }
        return null;
    }

    public void feedGoat(String tag, double kg) throws InvalidDataException {
        Goat g = findGoat(tag);
        if (g == null) throw new InvalidDataException("Goat not found.");
        g.feed(kg);
    }

    public void vaccinateGoat(String tag) throws InvalidDataException {
        Goat g = findGoat(tag);
        if (g == null) throw new InvalidDataException("Goat not found.");
        if (g.isSold()) throw new InvalidDataException("Cannot vaccinate a sold goat.");
        g.vaccinate();
    }

    public Sale sellGoat(String tag, String buyerName) throws InvalidDataException {
        Goat g = findGoat(tag);
        if (g == null) throw new InvalidDataException("Goat not found.");
        if (g.isSold()) throw new InvalidDataException("This goat is already sold.");
        if (g.getAge() < 12) throw new InvalidDataException("Goat must be at least 12 months old.");
        if (!g.isVaccinated()) throw new InvalidDataException("Goat must be vaccinated before selling.");
        if (buyerName == null || buyerName.trim().isEmpty()) {
            throw new InvalidDataException("Buyer name cannot be empty.");
        }

        Double price = g.calculatePrice();
        g.setStatus(GoatStatus.SOLD);
        Sale sale = new Sale(g, buyerName.trim(), price);
        sales.add(sale);
        return sale;
    }

    public void removeGoat(String tag) throws InvalidDataException {
        Goat g = findGoat(tag);
        if (g == null) throw new InvalidDataException("Goat not found.");
        goats.remove(g);
    }

    public void saveToFile() throws IOException {
        BufferedWriter gw = null;
        BufferedWriter sw = null;
        try {
            gw = new BufferedWriter(new FileWriter("goats.txt"));
            for (Goat g : goats) {
                gw.write(g.toFileLine());
                gw.newLine();
            }

            sw = new BufferedWriter(new FileWriter("sales.txt"));
            for (Sale s : sales) {
                sw.write(s.toFileLine());
                sw.newLine();
            }
        } finally {
            if (gw != null) gw.close();
            if (sw != null) sw.close();
        }
    }

    public void loadFromFile() throws IOException, InvalidDataException {
        File gFile = new File("goats.txt");
        if (gFile.exists()) {
            goats.clear();
            BufferedReader br = null;
            try {
                br = new BufferedReader(new FileReader(gFile));
                String line;
                while ((line = br.readLine()) != null) {
                    String[] p = line.split(",");
                    if (p.length == 6) {
                        Goat g = new Goat(p[0], p[1], Integer.parseInt(p[2]), Double.parseDouble(p[3]));
                        g.setVaccinated(Boolean.parseBoolean(p[4]));
                        g.setStatus(GoatStatus.valueOf(p[5]));
                        goats.add(g);
                    }
                }
            } finally {
                if (br != null) br.close();
            }
        }

        File sFile = new File("sales.txt");
        if (sFile.exists()) {
            sales.clear();
            BufferedReader br = null;
            try {
                br = new BufferedReader(new FileReader(sFile));
                String line;
                while ((line = br.readLine()) != null) {
                    String[] p = line.split(",");
                    if (p.length == 6) {
                        Sale s = new Sale(Integer.parseInt(p[0]), p[1], p[2],
                                Double.parseDouble(p[3]), p[4], Double.parseDouble(p[5]));
                        sales.add(s);
                    }
                }
            } finally {
                if (br != null) br.close();
            }
        }
    }

    public ArrayList<Goat> getGoats() { return goats; }
    public ArrayList<Sale> getSales() { return sales; }

    public int getSoldCount() {
        int count = 0;
        for (Goat g : goats) {
            if (g.isSold()) count++;
        }
        return count;
    }

    public double getTotalRevenue() {
        double total = 0;
        for (Sale s : sales) {
            total += s.getTotalPrice();
        }
        return total;
    }
}
