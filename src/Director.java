public class Director extends Approver{
    @Override
    boolean canHandle(DiscountRequest discountRequest) {
        return discountRequest.getDiscount() <=30;
    }

    @Override
    void handle(DiscountRequest discountRequest) {
        System.out.println("Директор оборил скидку " + discountRequest.getDiscount() + "%");
    }
}
