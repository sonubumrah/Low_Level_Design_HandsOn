package BookMyShow.enums.Entity;

import BookMyShow.enums.enums.City;

import java.util.List;

public class Theatre {
    private String theatreName;
    private City city;
    private List<Show> listOfShow;

    public Theatre(String theatreName, City city) {
        this.theatreName = theatreName;
        this.city = city;
    }

    public String getTheatreName() {
        return theatreName;
    }

    public City getCity() {
        return city;
    }
    public List<Show> getListOfShow(){
        return listOfShow;
    };
}
