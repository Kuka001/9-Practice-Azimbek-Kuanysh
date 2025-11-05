package Facade;

public class CleaningService {

    public void scheduleCleaning() {
        System.out.println("Уборка номера запланирована.");
    }

    public void performCleaning() {
        System.out.println("Уборка выполнена.");
    }
}