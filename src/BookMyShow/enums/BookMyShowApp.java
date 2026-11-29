package BookMyShow.enums;

import BookMyShow.enums.Entity.Seat;
import BookMyShow.enums.Entity.Show;
import BookMyShow.enums.Entity.Theatre;
import BookMyShow.enums.controller.BookingController;
import BookMyShow.enums.controller.TheatreController;
import BookMyShow.enums.enums.City;
import BookMyShow.enums.enums.SeatStatus;

import java.util.List;

public class BookMyShowApp {
    public static void main(String[] args) {
        BookingController bookingController=null;

        TheatreController theatreController=null;
        List<Theatre> theatres = theatreController.getTheatresByCity(City.MUMBAI);
        Theatre theatre = theatres.get(0);
        List<Show> shows = theatreController.findListOfShow(theatre);
        Show show = shows.get(0);
        List<Seat> seats = theatreController.findListOfSeat(show);
        for (int i = 0; i < seats.size(); i++) {
            Seat seat = seats.get(i);
            if (seat.getSeatStatus() == SeatStatus.AVAILABLE) {
                bookingController.bookSeat(theatre, show, List.of(seat));
                break;

            }
        }
    }
}



