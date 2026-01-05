package menu.controller;

import menu.view.InputView;
import menu.view.OutputView;

public class Controller {
    InputView inputView;
    OutputView outputView;
    public Controller() {
        inputView = new InputView();
        outputView = new OutputView();
    }

    public void run() {
        try{

        }catch (IllegalArgumentException e) {
            outputView.printErrorMessage(e.getMessage());
        }
    }
}
