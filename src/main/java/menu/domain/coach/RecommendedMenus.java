package menu.domain.coach;

import menu.domain.menu.Menus;

public class RecommendedMenus {
    private final Coach coach;
    private final Menus menus;

    public RecommendedMenus(Coach coach, Menus menus) {
        this.coach = coach;
        this.menus = menus;
    }
}
