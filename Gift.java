public class Gift {

    private final String name;
    private final double price;
    private final String maker;
    private final String receiver;

    public Gift(String name, double price, String maker, String receiver) {
        this.name = name;
        this.price = price;
        this.maker = maker;
        this.receiver = receiver;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getMaker() {
        return maker;
    }

    public String getReceiver() {
        return receiver;
    }

    @Override
    public String toString() {
        return name + ";" + price + ";" + maker + ";" + receiver;
    }

    public static Gift fromString(String line) {
        String[] parts = line.split(";");
        return new Gift(
                parts[0],
                Double.parseDouble(parts[1]),
                parts[2],
                parts[3]
        );
    }
}
