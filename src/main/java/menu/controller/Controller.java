package menu.controller;

import camp.nextstep.edu.missionutils.Randoms;
import menu.model.Category;
import menu.model.Coach;
import menu.utils.Validator;
import menu.view.InputView;
import menu.view.OutputView;

import java.util.ArrayList;

public class Controller {
    private InputView inputView;
    private OutputView outputView;
    private Category category;
    private ArrayList<Coach> coaches;
    private ArrayList<String> categoryList;

    public Controller() {
        inputView = new InputView();
        outputView = new OutputView();
        coaches = new ArrayList<>();
        categoryList = new ArrayList<>();
        category = new Category();
    }

    public void inputCoachName() {
        try{
            String inputName = inputView.readString();
            Validator.validateCsv(inputName,"[ERROR] 올바른 입력구조가 아님.");
            Validator.validateCsvTokenCount(inputName, 2,5,"[ERROR] 코치의 수는 2명에서 5명이어야 함.");
            String [] names = inputName.split(",");
            for(int i=0; i<names.length; i++) {
                names[i]=names[i].trim();
                if (names[i].length() <= 1 || names[i].length() > 4)
                    throw new IllegalArgumentException("[ERROR]: 코치의 이름은 최소 2글자에서 최대 4글자임.");
            }
            for(String name:names) {
                coaches.add(new Coach(name));
            }
        }catch (IllegalArgumentException e) {
            outputView.printErrorMessage(e.getMessage());
            inputCoachName();
        }
    }

    public void inputHateFood() {
        for(Coach coach:coaches) {
            while(true){
                try {
                    outputView.outputHate(coach.getName());
                    String hateFood = inputView.readString();
                    if(hateFood== null || hateFood.isBlank())
                        break;
                    String [] foods = hateFood.split(",");
                    for(int i=0; i<foods.length; i++) {
                        foods[i]=foods[i].trim();
                    }
                    Validator.validateCsv(hateFood, "[ERROR] 올바른 입력구조가 아님.");
                    Validator.validateCsvTokenCount(hateFood,0,2,"[ERROR]: 싫어하는 음식은 0개~2개 사이임.");
                    ArrayList<String> hate = new ArrayList<>();
                    for(String food:foods) {
                        hate.add(food);
                    }
                    coach.setHate(hate);
                    break;
                }catch (IllegalArgumentException e) {
                    outputView.printErrorMessage(e.getMessage());
                }
            }
        }
    }

    public void randomCategory() {
        ArrayList<String> categories = new ArrayList<>();
        categories.add("일식");
        categories.add("한식");
        categories.add("중식");
        categories.add("아시안");
        categories.add("양식");
        int []cnt = new int[5];
        for(int i=0; i<5; i++) {
            int randIdx = Randoms.pickNumberInRange(1, 5);
            randIdx--;
            cnt[randIdx]++;
            if(cnt[randIdx]==3) {
                cnt[randIdx]--;
                i--;
                continue;
            }
            String category = categories.get(randIdx);
            categoryList.add(category);
        }
    }

    public void pickMenu() {
        for(int i=0; i<categoryList.size(); i++) {
            for(int j=0; j<coaches.size(); j++) {
                ArrayList<String> hateFood = coaches.get(j).getHate();
                while (true) {
                    String menu = Category.pickMenu(categoryList.get(i));
                    if (!hateFood.contains(menu)) {
                        if (coaches.get(j).checkFood(menu) == false) {
                            coaches.get(j).setFood(menu);
                            coaches.get(j).setFoodForCheck(menu);
                            break;
                        }
                    }
                }
            }
        }
    }

    public void run() {
        outputView.startMenu();
        inputCoachName();
        inputHateFood();
        randomCategory();
        pickMenu();
        outputView.printResult(coaches, categoryList);
    }
}
