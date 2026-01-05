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
            outputView.startMenu();
            String inputName = inputView.readString();
            Validator.validateCsv(inputName,"[ERROR] 올바른 입력구조가 아님.");
            Validator.validateCsvTokenCount(inputName, 2,5,"[ERROR] 코치의 수는 2명에서 5명이어야 함.");
            String [] names = inputName.split(",");
            for(String name:names) {
                if (name.length() <= 1 || name.length() > 4)
                    throw new IllegalArgumentException("[ERROR]: 코치의 이름은 최소 2글자에서 최대 4글자임.");
            }
            for(String name:names) {
                coaches.add(new Coach(name));
            }
        }catch (IllegalArgumentException e) {
            outputView.printErrorMessage(e.getMessage());
        }
    }

    public void inputHateFood() {
        for(Coach coach:coaches) {
            try {
                outputView.outputHate(coach.getName());
                String hateFood = inputView.readString();
                Validator.validateCsv(hateFood, "[ERROR] 올바른 입력구조가 아님.");
                Validator.validateCsvTokenCount(hateFood,0,2,"[ERROR]: 싫어하는 음식은 0개~2개 사이임.");
                String [] foods = hateFood.split(",");
                ArrayList<String> hate = new ArrayList<>();
                for(String food:foods) {
                    hate.add(food);
                }
                coach.setHate(hate);
            }catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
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
            int randIdx = Randoms.pickNumberInRange(0, 4);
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
        for(int i=0; i<coaches.size(); i++) {
            ArrayList<String> hateFood = coaches.get(i).getHate();
            for(int j=0; j<categoryList.size(); j++) {
                while (true) {
                    String menu = Category.pickMenu(categoryList.get(j));
                    if (!hateFood.contains(menu)) {
                        if (coaches.get(i).checkFood(menu) == false) {
                            coaches.get(i).setFood(menu);
                            coaches.get(i).setFoodForCheck(menu);
                            break;
                        }
                    }
                }
            }
        }
    }

    public void run() {
        inputCoachName();
        inputHateFood();
        randomCategory();
        pickMenu();
        outputView.printResult(coaches, categoryList);
    }
}
