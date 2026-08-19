public class Tshirt {
    public static void main(String[] args) {

        int tshirtId = 101;
        String tshirtBrand = "Puma";
        String tshirtColor = "Black";
        String tshirtSize = "L";
        double tshirtPrice = 999.99;
        boolean isCotton = true;
        char tshirtGrade = 'A';
        long productCode = 1234567890L;
        float tshirtWeight = 0.35f;
        short sleeveLength = 25;
        byte warrantyMonths = 6;
        String fabricType = "Cotton";
        String manufacturerName = "Puma India";
        int stockAvailable = 120;
        String fitType = "Regular";
        String countryOfOrigin = "India";
        boolean isWashable = true;
        String genderType = "Unisex";
        double customerRating = 4.8;
        int soldQuantity = 450;

        System.out.println("Before Reinitialize");

        System.out.println("Tshirt Id " + tshirtId);
        System.out.println("Brand " + tshirtBrand);
        System.out.println("Color " + tshirtColor);
        System.out.println("Size " + tshirtSize);
        System.out.println("Price " + tshirtPrice);
        System.out.println("Is Cotton " + isCotton);
        System.out.println("Grade " + tshirtGrade);
        System.out.println("Product Code " + productCode);
        System.out.println("Weight " + tshirtWeight);
        System.out.println("Sleeve Length " + sleeveLength);
        System.out.println("Warranty Months " + warrantyMonths);
        System.out.println("Fabric Type " + fabricType);
        System.out.println("Manufacturer Name " + manufacturerName);
        System.out.println("Stock Available " + stockAvailable);
        System.out.println("Fit Type " + fitType);
        System.out.println("Country Of Origin " + countryOfOrigin);
        System.out.println("Is Washable " + isWashable);
        System.out.println("Gender Type " + genderType);
        System.out.println("Customer Rating " + customerRating);
        System.out.println("Sold Quantity " + soldQuantity);

        tshirtId = 102;
        tshirtBrand = "Nike";
        tshirtColor = "Blue";
        tshirtSize = "M";
        tshirtPrice = 1299.50;
        isCotton = false;
        tshirtGrade = 'B';
        productCode = 9876543210L;
        tshirtWeight = 0.40f;
        sleeveLength = 24;
        warrantyMonths = 12;
        fabricType = "Polyester";
        manufacturerName = "Nike India";
        stockAvailable = 200;
        fitType = "Slim";
        countryOfOrigin = "Vietnam";
        isWashable = true;
        genderType = "Men";
        customerRating = 4.6;
        soldQuantity = 600;

        System.out.println("\nAfter Reinitialize");

        System.out.println("Tshirt Id " + tshirtId);
        System.out.println("Brand " + tshirtBrand);
        System.out.println("Color " + tshirtColor);
        System.out.println("Size " + tshirtSize);
        System.out.println("Price " + tshirtPrice);
        System.out.println("Is Cotton " + isCotton);
        System.out.println("Grade " + tshirtGrade);
        System.out.println("Product Code " + productCode);
        System.out.println("Weight " + tshirtWeight);
        System.out.println("Sleeve Length " + sleeveLength);
        System.out.println("Warranty Months " + warrantyMonths);
        System.out.println("Fabric Type " + fabricType);
        System.out.println("Manufacturer Name " + manufacturerName);
        System.out.println("Stock Available " + stockAvailable);
        System.out.println("Fit Type " + fitType);
        System.out.println("Country Of Origin " + countryOfOrigin);
        System.out.println("Is Washable " + isWashable);
        System.out.println("Gender Type " + genderType);
        System.out.println("Customer Rating " + customerRating);
        System.out.println("Sold Quantity " + soldQuantity);
    }
}