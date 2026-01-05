package menu.view;

import menu.model.Coach;

import java.util.ArrayList;

public class OutputView {
    public void printErrorMessage(String message) {
        System.out.println(message);
    }

    public void outputHate(String name){
        System.out.println(name+"(이)가 못 먹는 메뉴를 입력해 주세요.");
    }

    public void printResult(ArrayList<Coach> coaches, ArrayList<String> categoryList){
        System.out.println("메뉴 추천 결과입니다.");
        System.out.println("[ 구분 | 월요일 | 화요일 | 수요일 | 목요일 | 금요일 ]");
        System.out.print("[ 카테고리 ");
        for(String str:categoryList){
            System.out.print(" | "+str);
        }
        System.out.println(" ]");
        for(int i=0; i<coaches.size(); i++){
            System.out.print("[ "+coaches.get(i).getName()+ " ");
            for(String str:coaches.get(i).getFood()){
                System.out.print(" | "+str);
            }
            System.out.println(" ]");
        }
        System.out.println("추천을 완료했습니다.");
    }

    public void startMenu(){
        System.out.println("점심 메뉴 추천을 시작합니다.");
        System.out.println();
        System.out.println("코치의 이름을 입력해 주세요. (, 로 구분)");
    }
}
