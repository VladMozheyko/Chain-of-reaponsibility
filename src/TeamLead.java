public class TeamLead extends Approver{
    @Override
    boolean canHandle(DiscountRequest discountRequest) {
        return discountRequest.getDiscount() <= 15;
    }

    @Override
    void handle(DiscountRequest discountRequest) {
        System.out.println("Руководитель одобрил скидку: " + discountRequest.getDiscount() +"%");
    }
}
