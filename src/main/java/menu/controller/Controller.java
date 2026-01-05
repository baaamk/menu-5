package menu.controller;

import menu.utils.Validator;
import menu.view.InputView;
import menu.view.OutputView;

public class Controller {
    InputView inputView;
    OutputView outputView;
    public Controller() {
        inputView = new InputView();
        outputView = new OutputView();
    }

    public void inputCoachName() {
        try{
            outputView.startMenu();
            String inputName = inputView.readString();
            Validator.validateCsv(inputName,"[ERROR] 올바른 입력구조가 아님.");
            Validator.validateCsvTokenCount(inputName, 2,5,"[ERROR] 코치의 수는 2명에서 5명이어야 함.");
            String [] names = inputName.split(",");
            for(String name:names){
                if(name.length()<=1 || name.length()>4)
                    throw new IllegalArgumentException("[ERROR]: 코치의 이름은 최소 2글자에서 최대 4글자임.")
            }
        }catch (IllegalArgumentException e) {
            outputView.printErrorMessage(e.getMessage());
        }
    }

    public void run() {
        inputCoachName();

    }
}
