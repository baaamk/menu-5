package menu.domain.menu;

import java.util.Arrays;
import java.util.List;

public enum MenuCategory {
    JAPANESE("일식", Arrays.asList(JapaneseMenu.values())),
    KOREAN("한식", Arrays.asList(KoreanMenu.values())),
    CHINESE("중식", Arrays.asList(ChineseMenu.values())),
    ASIAN("아시안", Arrays.asList(AsianMenu.values())),
    WESTERN("양식", Arrays.asList(WesternMenu.values()));

    private String category;
    private List<Menu> menus;

    MenuCategory(String category, List<Menu> menus) {
        this.category = category;
        this.menus = menus;
    }

    public static Menu of(String menuName) {
        return Arrays.stream(MenuCategory.values())
                .flatMap(menus -> menus.menus.stream())
                .filter(menu -> menu.isSameName(menuName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("[ERROR] 존재하지 않는 메뉴입니다."));
    }

    public List<Menu> getMenus() {
        return menus;
    }
}
