package menu.model;

import java.util.ArrayList;

public class Coach {
    private String name;
    private ArrayList<String> hate = new ArrayList<>();

    public Coach(String name) {
        this.name = name;
    }
    public void setHate(ArrayList<String>list) {
        hate = list;
    }
    public ArrayList<String> getHate() {
        return hate;
    }
    public String getName() {
        return name;
    }
}
