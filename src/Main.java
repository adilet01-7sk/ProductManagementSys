public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("mouse");
        products[0].setCategory("Electronics");
        products[0].setPrice(12000.0);

        products[1] = new Product("lamp", "Lighting", 11500.0);

        products[2] = new Product();
        products[2].setName("pen");
        products[2].setCategory("Stationery");
        products[2].setPrice(200.0);

        products[3] = new Product("keyboard", "Electronics", 15500.0);

        products[4] = new Product("fridge ", "Kitchen", 10000.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i].toString());
        }
    }
}