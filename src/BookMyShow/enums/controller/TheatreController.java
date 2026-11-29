package BookMyShow.enums.controller;

import BookMyShow.enums.Entity.Seat;
import BookMyShow.enums.Entity.Show;
import BookMyShow.enums.Entity.Theatre;
import BookMyShow.enums.enums.City;

import java.util.List;
import java.util.Map;

public class TheatreController {
    private Map<City, List<Theatre>> cityToTheatres;

    public TheatreController(Map<City, List<Theatre>> cityToTheatres) {
        this.cityToTheatres = cityToTheatres;
    }
    public List<Theatre> getTheatresByCity(City city) {
        if(!cityToTheatres.containsKey(city)) {
            throw new IllegalArgumentException("No theatres found for the given city: " + city);
        }
        return cityToTheatres.get(city);
    }
    public List<Show> findListOfShow(Theatre theatre){
        return theatre.getListOfShow();
    }
    public List<Seat> findListOfSeat(Show show){
        return show.getScreen().getSeats();
    }
    public void addTheatre(City city, Theatre theatre) {
        cityToTheatres.computeIfAbsent(city, k -> new java.util.ArrayList<>()).add(theatre);
    }
}
