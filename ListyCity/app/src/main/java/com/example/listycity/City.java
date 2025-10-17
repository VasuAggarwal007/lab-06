package com.example.listycity;

/**
 * Represents a city with its name and province.
 */
public class City implements Comparable {
    private String city;
    private String province;

    /**
     * Constructs a new City object
     * @param city: name of the city
     * @param province: name of the province
     */
    public City(String city,String province){
        this.city = city;
        this.province = province;
    }

    /**
     * returns the name of the city
     * @return the city name
     */
    public String getCity(){
        return city;
    }

    /**
     * returns the name of the province
     * @return the province name
     */
    public String getProvince(){
        return province;
    }

    /**
     * Sets the name of the province
     * @param province the new name of the province
     */
    public void setProvince(String province){
        this.province = province;
    }

    /**
     * Sets the name of the city
     * @param city the new name of the city
     */
    public void setCity(String city){
        this.city = city;
    }

    @Override
    /**
     * This method compares cities based on city name field
     * @return -1 if the caller is greater than the city name field
     */
    public int compareTo(Object o) {
        City city = (City) o; //typecasting
        return this.city.compareTo(city.getCity());
    }
}
