public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("P001", "A phone 17 pro max ", 3200.00, 10.0);
        Product p2 = new Product("P002", "i phone 14 pro max ", 1150.00, 20.0);

        System.out.println("soo bandhiga a phone 17 pro max ");
        System.out.println("-----------------------------------------------");

        System.out.println("sheyga : " + p1.getName());
        System.out.printf("qiimaha hore: $%.2f%n", p1.getPrice());
        System.out.printf("qiimaha kadib qiima dhimista  (%.0f%%): $%.2f%n", p1.getDiscount(), p1.priceAfterDiscount());
        System.out.printf("kama dambesta qiimaha  5%% VAT: $%.2f%n", p1.finalPrice());
        System.out.printf("soo koobid: $%.2f → $%.2f → $%.2f%n",
                p1.getPrice(), p1.priceAfterDiscount(), p1.finalPrice());

        System.out.println("                                                     ");

        System.out.println("soo bandhiga a phone 14 pro max");
        System.out.println("-----------------------------------------------");
        System.out.println("sheyga: " + p2.getName());
        System.out.printf("qiimaha hore: $%.2f%n", p2.getPrice());
        System.out.printf("qiimaha kadib qiima dhimista  (%.0f%%): $%.2f%n", p2.getDiscount(), p2.priceAfterDiscount());
        System.out.printf("kama dambesta qiimah 5%% VAT: $%.2f%n", p2.finalPrice());
        System.out.printf("soo koobid : $%.2f → $%.2f → $%.2f%n",
                p2.getPrice(), p2.priceAfterDiscount(), p2.finalPrice());
    }
}