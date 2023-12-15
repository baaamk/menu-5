package menu.domain.menu;

import java.util.Arrays;

public enum JapaneseMenu implements Menu {
    GYDON("규동"),
    UDON("우동"),
    MISO_SOUP("미소시루"),
    SUSHI("스시"),
    KATSUDON("가츠동"),
    ONIGIRI("오니기리"),
    HIGH_RICE("하이라이스"),
    RAMEN("라멘"),
    OKONOMIYAKI("오코노미야끼");

    private String name;

    JapaneseMenu(String name) {
        this.name = name;
    }

    @Override
    public boolean isSameName(String name) {
        return this.name.equals(name);
    }
}
