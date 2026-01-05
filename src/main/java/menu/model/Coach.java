package menu.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Coach {
    private String name;
    private ArrayList<String> hate = new ArrayList<>();
    private ArrayList<String> food = new ArrayList<>();
    private Set<String> set = new HashSet<>();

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
    public void setFoodForCheck(String name){
        set.add(name);
    }
    public boolean checkFood(String name){
        if(set.contains(name)) return true;
        return false;
    }

    public String getName() {
        return name;
    }
}
