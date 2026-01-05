package menu.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public String readString() {
        System.out.println("한 줄 입력");
        return Console.readLine();
    }
}