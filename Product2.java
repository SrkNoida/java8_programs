package org.example.java8;

public class Product2 {
    int id;
    Double price;
    String name;
    String city;

    public Product2(int id, Double price, String name, String city){
        this.id = id;
        this.price = price;
        this.name = name;
        this.city = city;
    }

    @Override
    public String toString() {
        return "Product2{" +
                "id=" + id +
                ", price=" + price +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
