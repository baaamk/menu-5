package menu.domain.recommender;

import menu.domain.coach.AvoidableMenus;
import menu.domain.coach.RecommendedMenus;
import menu.domain.menu.MenuCategory;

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
        List<MenuCategory> recommendedCategories = selectCategories();
        return Collections.emptyList();
    }

    private List<MenuCategory> selectCategories() {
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
}
