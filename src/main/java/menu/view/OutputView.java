package menu.view;

public class OutputView {
    public void printErrorMessage(String message) {
        System.out.println(message);
    }

    public void outputHate(String name){
        System.out.println(name+"(이)가 못 먹는 메뉴를 입력해 주세요.");
    }

    public void startMenu(){
        System.out.println("점심 메뉴 추천을 시작합니다.");
        System.out.println();
        System.out.println("코치의 이름을 입력해 주세요. (, 로 구분)");
    }
}
