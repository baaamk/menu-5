package menu.service;

import menu.domain.coach.AvoidableMenus;
import menu.domain.coach.Coach;
import menu.domain.coach.Coaches;
import menu.domain.menu.Menu;
import menu.domain.menu.MenuCategory;
import menu.domain.menu.Menus;
import menu.domain.recommender.MenusRecommender;

import java.util.List;
import java.util.stream.Collectors;

public class MenuService {
    private final MenusRecommender menusRecommender;

    public MenuService(MenusRecommender menusRecommender) {
        this.menusRecommender = menusRecommender;
    }

    public Coaches getCoaches(List<String> coachNames) {
        return new Coaches(coachNames.stream()
                .map(Coach::new)
                .collect(Collectors.toList()));
    }

    public AvoidableMenus getAvoidableMenus(Coach coach, List<String> avoidableMenuNames) {
        Menus avoidableMenus = new Menus(avoidableMenuNames.stream()
                .map(MenuCategory::of)
                .collect(Collectors.toList()));

        return new AvoidableMenus(coach, avoidableMenus);
    }
}
