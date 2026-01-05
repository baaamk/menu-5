package menu.model;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Category {
    public static String[] japan = {"규동", "우동", "미소시루", "스시", "가츠동", "오니기리", "하이라이스", "라멘", "오코노미야끼" };
    public static String[] korean = {"김밥", "김치찌개", "쌈밥", "된장찌개", "비빔밥", "칼국수", "불고기", "떡볶이", "제육볶음"};
    public static String[] chinese = { "깐풍기", "볶음면", "동파육", "짜장면", "짬뽕", "마파두부", "탕수육", "토마토 달걀볶음", "고추잡채"};
    public static String[] asian = {"팟타이", "카오 팟", "나시고렝", "파인애플 볶음밥", "쌀국수", "똠얌꿍", "반미", "월남쌈", "분짜"};
    public static String[] western = {"라자냐", "그라탱", "뇨끼", "끼슈", "프렌치 토스트", "바게트", "스파게티", "피자", "파니니"};
    public static List<String> menu0,menu1,menu2,menu3,menu4;

    public Category() {
        menu0 = new ArrayList<>(Arrays.asList(japan));
        menu1 = new ArrayList<>(Arrays.asList(korean));
        menu2 = new ArrayList<>(Arrays.asList(chinese));
        menu3 = new ArrayList<>(Arrays.asList(asian));
        menu4 = new ArrayList<>(Arrays.asList(western));
    }

    public static String pickMenu(String category){
        if(category.equals("일식")) {
            String food = Randoms.shuffle(menu0).get(0);
            return food;
        }
        else if(category.equals("한식")) {
            String food = Randoms.shuffle(menu1).get(0);
            return food;
        }
        else if(category.equals("중식")) {
            String food = Randoms.shuffle(menu2).get(0);
            return food;
        }
        else if(category.equals("아시안")) {
            String food = Randoms.shuffle(menu3).get(0);
            return food;
        }
        else if(category.equals("양식")) {
            String food = Randoms.shuffle(menu4).get(0);
            return food;
        }

        return null;
    }
}
