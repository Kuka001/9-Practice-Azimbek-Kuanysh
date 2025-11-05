package Facade;

public class Main {
    public static void main(String[] args) {
        HotelFacade hotelFacade = new HotelFacade();
        hotelFacade.bookRoomWithFoodAndCleaning();

        hotelFacade.organizeEventWithRoomsAndEquipment();

        hotelFacade.bookTableInRestaurantWithTaxi();

        hotelFacade.cancelAllBookings();
        hotelFacade.requestCleaning();
    }
}