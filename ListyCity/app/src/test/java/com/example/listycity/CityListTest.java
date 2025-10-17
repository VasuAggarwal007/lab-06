package com.example.listycity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CityListTest {
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    //Test to check if the method adds a City object to the list
    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    //Test to check if adding duplicate City object, throws an exception.
    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    //Test to check if the method contains the City object.
    @Test
    void testHasCity(){
        CityList cityList = mockCityList();
        City city = new City("Vancouver","British Columbia");
        cityList.add(city);
        assertTrue(cityList.hasCity(city));

    }

    //Test to check if the method deletes a City object from the list.
    @Test
    void testDeleteCity(){
        CityList cityList = mockCityList();
        City city = new City("Montreal","Quebec");

        cityList.add(city);
        cityList.delete(city);

        assertFalse(cityList.hasCity(city));
    }

    //Test to check if deleting a City object not in the city, throws an exception.
    @Test
    void testDeleteCityThrowsException(){
        CityList cityList = mockCityList();
        City city = new City("Toronto","Ontario");

        assertThrows(IllegalArgumentException.class, () -> cityList.delete(city));

    }

    //Test to check if methods returns the correct size of the list.
    @Test
    void testCountCities(){
        CityList cityList = mockCityList();
        cityList.add(new City("Regina","Saskatchewan"));
        cityList.add(new City("Cold Lake","Alberta"));

        assertEquals(3, cityList.countCities()); // expected count is 3 because the list always has edmonton due to mockCity() method.
    }


    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
        // This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
        // is the same as the city returned by mockCity()

        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        // This pushes down the original city
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        // Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));

}}