class Product {
    int id;
    String name;

    Product(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Exercise2_EcommerceSearch {
    public static void main(String[] args) {

        Product[] products = {
            new Product(1, "Laptop"),
            new Product(2, "Mobile"),
            new Product(3, "Mouse")
        };

        String search = "Mobile";
        boolean found = false;

        for (Product p : products) {
            if (p.name.equalsIgnoreCase(search)) {
                System.out.println("Id: " + p.id);
                System.out.println("Name: " + p.name);
                found = true;
            }
        }

        if (!found)
            System.out.println("Product Not Found");
    }
}