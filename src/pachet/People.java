package pachet;

import java.util.ArrayList;
import java.util.List;

public class People {
    private String name;
    private String lastName;
    private int id;
    private int car_id;
    private String phoneNumber;
    private String email;

    public static List allPeople = new ArrayList<>();

    public People() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getCar_id(){
        return car_id;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber1){
        this.phoneNumber = phoneNumber1;
    }

    public int getCarID(){
        return id;
    }

    public void setCar_id(int carID){
        this.car_id = carID;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public People(String name, String lastName, int carId, String phone, String email) {
        this.name = name;
        this.lastName= lastName;
        this.car_id = carId;
        this.phoneNumber = phone;
        this.email = email;
    }

    public String toString(){
        return "Nume: "+name
                +"\n Nume de Familie: "+lastName
                +"\n Masina inchiriata: "+car_id
                +"\n Nr. de telefon: "+phoneNumber
                +"\n Email: "+email;
    }

    public static String displayPeople(){
        StringBuilder sb = new StringBuilder();
        sb.append("Toate persoanele:\n");
        for (int i = 0; i < allPeople.size(); i++){
            sb.append("Persoane ").append(i+1).append("\n");
            sb.append(allPeople.get(i).toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}