package menu.domain.menu;

import java.util.Arrays;

public enum KoreanMenu implements Menu {
    KIMBAP("김밥"),
    KIMCHI_STEW("김치찌개"),
    SSAMBAP("쌈밥"),
    SOYBEAN_PASTE_STEW("된장찌개"),
    BIBIMBAP("비빔밥"),
    KALGUKSU("칼국수"),
    BULGOGI("불고기"),
    TTEOKBOKKI("떡볶이"),
    STIR_FRIED_PORK("제육볶음");

    private String name;

    KoreanMenu(String name) {
        this.name = name;
    }

    @Override
    public boolean isSameName(String name) {
        return this.name.equals(name);
    }
}
