package edu.ecommerce;

public class Order {
    private String orderId;
    private String customerName;
    private double total;

    public Order(String orderId, String customerName){
        this.orderId = orderId;
        this.customerName = customerName;
        this.total = 0;
    }

    public class OrderItem{
        private String productName;
        private double price;
        private int quantity;

        public OrderItem(String productName, double price, int quantity){
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
        }

        double getSubtotal(){
            return price * quantity;
        }

        public String getProductName(){
            return productName;
        }

        public int getQuantity() {
            return quantity;
        }

        public double getPrice() {
            return price;
        }
    }

    double hitungTotal(OrderItem[] items){
        total = 0;
        for (OrderItem item : items){
            total += item.getSubtotal();
        }
        return total;
    }

    public void tampilkanRincian(OrderItem[] items){
        System.out.println("Order ID       : " + orderId);
        System.out.println("Customer Name  : " + customerName);
        System.out.println("================================");

        for (OrderItem item : items) {
            System.out.println("Produk  : " + item.getProductName());
            System.out.println("Harga   : " + item.getPrice());
            System.out.println("Qty     : " + item.getQuantity());
            System.out.println("Subtotal: " + item.getSubtotal());
            System.out.println("----------------------------");
        }

        System.out.println("TOTAL: " + total);
    }


}
