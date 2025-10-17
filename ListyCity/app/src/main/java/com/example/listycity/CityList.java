package com.example.listycity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This class holds our city type object
 */
public class CityList {

    private List<City> cities = new ArrayList<>();

    /**
     * This method adds a City type object to the cities list
     * @param city: the object to add
     */
    public void add(City city) {
        if(cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * The method checks if the cities contains the City object.
     * @param city: city to be checked in the list.
     * @return true if the city is already in the list.
     */
    public boolean hasCity(City city){
        return cities.contains(city);
    }

    /**
     * The method removes City object from the city list.
     * @param city: the object to be removed
     */
    public void delete(City city){
        if(!hasCity(city)){
            throw new IllegalArgumentException("City not found in list");
        }
        cities.remove(city);
    }

    /**
     * The method returns the size of the city list
     * @return size of the city list
     */
    public int countCities(){
        return cities.size();
    }

    /**
     * returns the list of cities
     * @return the cities
     */
    public List<City> getCities(){
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }
}
