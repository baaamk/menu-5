package menu.domain.recommender;

import menu.domain.coach.AvoidableMenus;
import menu.domain.coach.RecommendedMenus;
import menu.domain.menu.MenuCategory;
import menu.domain.menu.Menus;

import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MenusRecommender {
    private static final int RECOMMENDED_MENU_NUMBER = 5;
    private static final int MAX_CATEGORY_DUPLICATE_NUMBER = 2;

    private final CategorySelector categorySelector;
    private final MenuSelector menuSelector;

    public MenusRecommender(CategorySelector categorySelector, MenuSelector menuSelector) {
        this.categorySelector = categorySelector;
        this.menuSelector = menuSelector;
    }

    public List<RecommendedMenus> recommendMenus(List<AvoidableMenus> avoidableMenus) {
        List<MenuCategory> recommendedCategories = recommendCategories();

        return avoidableMenus.stream()
                .map(avoidableMenu -> recommendMenus(recommendedCategories, avoidableMenu))
                .collect(Collectors.toList());
    }

    private List<MenuCategory> recommendCategories() {
        while (true) {
            List<MenuCategory> categories = categorySelector.selectCategories(RECOMMENDED_MENU_NUMBER);
            if (!isDuplicateMoreThanMaxNumber(categories)) {
                return categories;
            }
        }
    }

    private boolean isDuplicateMoreThanMaxNumber(List<MenuCategory> categories) {
        return categories.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .values()
                .stream()
                .anyMatch(count -> count > MAX_CATEGORY_DUPLICATE_NUMBER);
    }

    private RecommendedMenus recommendMenus(List<MenuCategory> categories, AvoidableMenus avoidableMenus) {
        while (true) {
            Menus recommendedMenus = new Menus(categories.stream()
                    .map(menuSelector::selectMenu)
                    .collect(Collectors.toList()));
            if (checkRecommendedMenus(recommendedMenus, avoidableMenus)) {
                return new RecommendedMenus(avoidableMenus.getCoach(), recommendedMenus);
            }
        }
    }

    private boolean checkRecommendedMenus(Menus recommendedMenus, AvoidableMenus avoidableMenus) {
        return !recommendedMenus.isDuplicate() && !hasAvoidableMenus(recommendedMenus, avoidableMenus);
    }

    private boolean hasAvoidableMenus(Menus recommendedMenus, AvoidableMenus avoidableMenus) {
        return recommendedMenus.hasSameMenu(avoidableMenus.getMenus());
    }
}
