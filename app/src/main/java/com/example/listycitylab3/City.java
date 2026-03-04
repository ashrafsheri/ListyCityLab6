package com.example.listycitylab3;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {

    /** The name of the city. */
    private String city;

    /** The name of the province the city belongs to. */
    private String province;

    /**
     * Constructs a City with the given city name and province.
     *
     * @param city     The name of the city.
     * @param province The name of the province.
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     *
     * @return The city name.
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Returns the name of the province.
     *
     * @return The province name.
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another city by city name, lexicographically.
     *
     * @param city The city to compare to.
     * @return A negative integer, zero, or a positive integer as this city name
     *         is less than, equal to, or greater than the other city name.
     */
    @Override
    public int compareTo(City city) {
        return this.city.compareTo(city.getCityName());
    }

    /**
     * Checks equality between this city and another object.
     * Two cities are considered equal if they have the same city name and province.
     *
     * @param o The object to compare with.
     * @return {@code true} if the other object is a City with the same city name
     *         and province; {@code false} otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return this.city.equals(other.city) && this.province.equals(other.province);
    }

    /**
     * Returns a hash code based on the city name and province.
     *
     * @return The hash code for this city.
     */
    @Override
    public int hashCode() {
        int result = city.hashCode();
        result = 31 * result + province.hashCode();
        return result;
    }
}
