public class Manager extends Approver{

    @Override
    boolean canHandle(DiscountRequest discountRequest) {
        return discountRequest.getDiscount() <=5;
    }

    @Override
    void handle(DiscountRequest discountRequest) {
        System.out.println("Менеджер одобрил скидку: " + discountRequest.getDiscount() + "%");
    }
}
