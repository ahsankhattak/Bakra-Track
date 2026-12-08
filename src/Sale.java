public class Sale {
    private int receiptNo;
    private String goatTag;
    private String breed;
    private double weight;
    private String buyerName;
    private double totalPrice;

    private static int nextReceiptNo = 1001;

    public Sale(Goat goat, String buyerName, double totalPrice) {
        this.receiptNo = nextReceiptNo++;
        this.goatTag = goat.getTag();
        this.breed = goat.getBreed();
        this.weight = goat.getWeight();
        this.buyerName = buyerName;
        this.totalPrice = totalPrice;
    }

    public Sale(int receiptNo, String goatTag, String breed, double weight, String buyerName, double totalPrice) {
        this.receiptNo = receiptNo;
        this.goatTag = goatTag;
        this.breed = breed;
        this.weight = weight;
        this.buyerName = buyerName;
        this.totalPrice = totalPrice;
        if (receiptNo >= nextReceiptNo) {
            nextReceiptNo = receiptNo + 1;
        }
    }

    public int getReceiptNo() { return receiptNo; }
    public String getGoatTag() { return goatTag; }
    public String getBreed() { return breed; }
    public String getBuyerName() { return buyerName; }
    public double getTotalPrice() { return totalPrice; }

    public String getReceiptText() {
        return "==============================\n"
             + "      BAKRATRACK RECEIPT      \n"
             + "==============================\n"
             + "Receipt No : " + receiptNo + "\n"
             + "Goat Tag   : " + goatTag + "\n"
             + "Breed      : " + breed + "\n"
             + "Weight     : " + weight + " kg\n"
             + "Buyer Name : " + buyerName + "\n"
             + "Total Price: Rs. " + String.format("%.0f", totalPrice) + "\n"
             + "==============================\n"
             + "  Thank you for your purchase!";
    }

    public String toFileLine() {
        return receiptNo + "," + goatTag + "," + breed + "," + weight + "," + buyerName + "," + totalPrice;
    }
}
