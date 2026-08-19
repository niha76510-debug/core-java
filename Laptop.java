public class Laptop {
    public static void main(String[] args) {

        String brand = "Dell";
        String model = "Inspiron";
        String processor = "Intel i5";
        int ram = 8;
        int storage = 512;
        String storageType = "SSD";
        double price = 55000.0;
        String color = "Silver";
        double screenSize = 15.6;
        boolean touchScreen = false;

        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Processor: " + processor);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("Storage Type: " + storageType);
        System.out.println("Price: " + price);
        System.out.println("Color: " + color);
        System.out.println("Screen Size: " + screenSize + " inches");
        System.out.println("Touch Screen: " + touchScreen);
    }
}