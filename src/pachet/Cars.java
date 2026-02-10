package pachet;

import java.util.ArrayList;
import java.util.List;

public class Cars {
    public String name;
    public String price;
    private int car_ID;
    public int year;
    public double engine;
    public boolean available;

    public Cars(String name, String price, int id, int year, double engine) {
        this.name = name;
        this.price = price;
        setId(id);
        this.year = year;
        this.engine = engine;
        this.available = true;

    }

    public int getId() {
        return car_ID;
    }

    public void setId(int id) {
        this.car_ID = id;
    }

    public static List allCars = new ArrayList<>();

    public String toString(){
        return "Model:  "+name
                +"\nPret: "+price
                +"\nID: "+getId()
                +"\nAn : " +year
                +"\nMotorizare: " +engine
                +"\nDisponiilitate: "+available;
    }

    public static String displayCars(){
        StringBuilder sb = new StringBuilder();
        sb.append("Toate masinile:\n");
        for (int i = 0; i < allCars.size(); i++){
            sb.append("Masina ").append(i+1).append("\n");
            sb.append(allCars.get(i).toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}