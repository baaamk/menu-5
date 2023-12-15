package menu.domain.menu;

public enum ChineseMenu implements Menu {
    KANPUNG_GI("깐풍기"),
    FRIED_NOODLES("볶음면"),
    DONGPO_PORK("동파육"),
    BLACK_BEAN_NOODLES("짜장면"),
    JJAMPPONG("짬뽕"),
    MAPO_TOFU("마파두부"),
    SWEET_AND_SOUR_PORK("탕수육"),
    TOMATO_STIR_FRIED_EGG("토마토 달걀볶음"),
    RED_PEPPER_JAPCHAE("고추잡채");

    private String name;

    ChineseMenu(String name) {
        this.name = name;
    }

    @Override
    public boolean isSameName(String name) {
        return this.name.equals(name);
    }
}
