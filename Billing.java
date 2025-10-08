public class Billing {
    private double totalAmount;

    public Billing(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void showBill() {
        System.out.println("========== BILL ==========");
        System.out.println("Total Amount: ₹" + totalAmount);
        System.out.println("==========================");
    }
}