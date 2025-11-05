package Facade;

public class HotelFacade {
    private RoomBookingSystem roomBookingSystem;
    private RestaurantSystem restaurantSystem;
    private EventManagementSystem eventManagementSystem;
    private CleaningService cleaningService;

    public HotelFacade() {
        this.roomBookingSystem = new RoomBookingSystem();
        this.restaurantSystem = new RestaurantSystem();
        this.eventManagementSystem = new EventManagementSystem();
        this.cleaningService = new CleaningService();
    }

    public void bookRoomWithFoodAndCleaning() {
        System.out.println("--- Бронирование номера с едой и уборкой ---");
        roomBookingSystem.bookRoom();
        restaurantSystem.orderFood();
        cleaningService.scheduleCleaning();
    }

    public void organizeEventWithRoomsAndEquipment() {
        System.out.println("--- Организация мероприятия с бронированием номеров и оборудования ---");
        eventManagementSystem.bookConferenceRoom();
        eventManagementSystem.orderEquipment();
        roomBookingSystem.bookRoom();
    }

    public void bookTableInRestaurantWithTaxi() {
        System.out.println("--- Бронирование стола в ресторане с вызовом такси ---");
        restaurantSystem.bookTable();
        restaurantSystem.orderTaxi();
    }

    public void cancelAllBookings() {
        System.out.println("--- Отмена всех бронирований ---");
        roomBookingSystem.cancelBooking();
    }

    public void requestCleaning() {
        System.out.println("--- Запрос на уборку ---");
        cleaningService.performCleaning();
    }
}