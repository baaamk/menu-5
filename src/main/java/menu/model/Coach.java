package menu.model;

import java.util.ArrayList;

public class Coach {
    private String name;
    private ArrayList<String> hate = new ArrayList<>();
    private ArrayList<String> food = new ArrayList<>();

    public Coach(String name) {
        this.name = name;
    }
    public void setHate(ArrayList<String>list) {
        hate = list;
    }
    public ArrayList<String> getHate() {
        return hate;
    }
    public void setFood(String food) {
        this.food.add(food);
    }
    public ArrayList<String> getFood() {
        return food;
    }

    public String getName() {
        return name;
    }
}
