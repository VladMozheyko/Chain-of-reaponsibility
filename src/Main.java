//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    /*
    Паттерн "Цепочка ответсвенности"
    1) Создать запрос
    2) Создать контракт для исполнения и передачи ответветсвенности
    3) Создать логику передачи ответсвенноти
    4) Создать конкретных исполнителей
    5) Создать саму цепочку

    ДЗ
    1) Вдумчиво переписать
    2) Создать свою цепочку ответсвенности
     */
    public static void main(String[] args) {
        Approver manager = new Manager();
        Approver teamLead = new TeamLead();
        Approver director = new Director();

        manager.setNext(teamLead);
        teamLead.setNext(director);

        manager.approve(new DiscountRequest(3));
        manager.approve(new DiscountRequest(10));
        manager.approve(new DiscountRequest(25));
        manager.approve(new DiscountRequest(50));
    }
}