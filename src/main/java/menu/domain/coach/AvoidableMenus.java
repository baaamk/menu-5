package menu.domain.coach;

import menu.domain.menu.Menu;
import menu.domain.menu.Menus;

public final class AvoidableMenus {
    private static final int MINIMUM_NUMBER_OF_MENUS = 0;
    private static final int MAXIMUM_NUMBER_OF_MENUS = 2;

    private final Coach coach;
    private final Menus menus;

    public AvoidableMenus(Coach coach, Menus menus) {
        validateNumber(menus);
        this.coach = coach;
        this.menus = menus;
    }

    private void validateNumber(Menus menus) {
        if (!menus.isNumberRange(MINIMUM_NUMBER_OF_MENUS, MAXIMUM_NUMBER_OF_MENUS)) {
            throw new IllegalArgumentException(
                    String.format("[ERROR] 못 먹는 메뉴는 %d 개에서 %d 개 사이여야 합니다.",
                            MINIMUM_NUMBER_OF_MENUS, MAXIMUM_NUMBER_OF_MENUS));
        }
    }

    public Coach getCoach() {
        return coach;
    }

    public Menus getMenus() {
        return menus;
    }
}
