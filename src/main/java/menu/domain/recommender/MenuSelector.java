package menu.domain.recommender;

import menu.domain.menu.Menu;
import menu.domain.menu.MenuCategory;

import java.util.List;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class MenuSelector {
    private static final int MENU_SELECT_INDEX = 0;

    private final UnaryOperator<List<Menu>> menuShuffler;

    public MenuSelector(UnaryOperator<List<Menu>> menuShuffler) {
        this.menuShuffler = menuShuffler;
    }

    public Menu selectMenu(MenuCategory menuCategory) {
        List<Menu> menus = menuShuffler.apply(menuCategory.getMenus());
        return menus.get(MENU_SELECT_INDEX);
    }
}
