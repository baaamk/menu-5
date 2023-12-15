package menu.domain.coach;

import menu.domain.menu.Menu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AvoidableMenus {
    private static final int MINIMUM_NUMBER_OF_MENUS = 0;
    private static final int MAXIMUM_NUMBER_OF_MENUS = 2;
    private final List<Menu> menus;

    public AvoidableMenus(List<Menu> menus) {
        this.menus = new ArrayList<>(menus);
        validateNumber();
    }

    private void validateNumber() {
        if (menus.size() < MINIMUM_NUMBER_OF_MENUS || menus.size() > MAXIMUM_NUMBER_OF_MENUS) {
            throw new IllegalArgumentException(
                    String.format("[ERROR] 못 먹는 메뉴는 %d 개에서 %d 개 사이여야 합니다.",
                            MINIMUM_NUMBER_OF_MENUS, MAXIMUM_NUMBER_OF_MENUS));
        }
    }

    public List<Object> getMenus() {
        return Collections.unmodifiableList(menus);
    }
}
