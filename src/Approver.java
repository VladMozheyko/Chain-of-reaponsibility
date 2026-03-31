public abstract class Approver {

    protected Approver next;

    public void setNext(Approver next){
        this.next = next;
    }

    public void approve(DiscountRequest discountRequest){
        if(canHandle(discountRequest)){
            handle(discountRequest);
        }
        else if (next != null) {
            next.approve(discountRequest);
        }
        else {
            System.out.println("Никто не может одобрить скидку " + discountRequest.getDiscount() +"%");
        }
    }

    abstract boolean canHandle(DiscountRequest discountRequest);

    abstract void handle(DiscountRequest discountRequest);
}
