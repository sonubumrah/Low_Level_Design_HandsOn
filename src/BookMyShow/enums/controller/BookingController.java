package BookMyShow.enums.controller;

import BookMyShow.enums.Entity.Movie;
import BookMyShow.enums.Entity.Seat;
import BookMyShow.enums.Entity.Show;
import BookMyShow.enums.Entity.Theatre;

import java.util.List;
import java.util.UUID;

public class BookingController {
    private PaymentController paymentController;

    public BookingController(PaymentController paymentController) {
        this.paymentController = paymentController;
    }

    public void bookSeat(Theatre theatre, Show show, List<Seat> seatNumbers) {
        double totalAmount = 0.0;

        for (Show s : theatre.getListOfShow()) {
            if (s.getShowId().equals(show.getShowId())) {
                for (Seat seat : s.getScreen().getSeats()) {
                    if (seatNumbers.contains(seat)) {
                        seat.setSeatStatus(BookMyShow.enums.enums.SeatStatus.BOOKED);
                        totalAmount += seat.getPrice();
                    }
                }
            }
        }
        paymentController.processPayment(BookMyShow.enums.enums.PaymentMethod.CREDIT_CARD, totalAmount);
    }
    public void cancelBooking(Theatre theatre, Show show, List<Seat> seatNumbers) {
        for (Show s : theatre.getListOfShow()) {
            if (s.getShowId().equals(show.getShowId())) {
                for (Seat seat : s.getScreen().getSeats()) {
                    if (seatNumbers.contains(seat)) {
                        seat.setSeatStatus(BookMyShow.enums.enums.SeatStatus.AVAILABLE);
                    }
                }
            }
        }
    }
    public Show getShowByBookingId(UUID bookingId) {
        return null;
    }
    public List<Show> getShowsByUser(UUID userId) {
        return null;
    }
}
