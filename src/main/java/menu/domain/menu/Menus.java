package menu.domain.menu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Menus {
    private final List<Menu> menus;

    public Menus(List<Menu> menus) {
        this.menus = new ArrayList<>(menus);
    }

    public List<Menu> getMenus() {
        return Collections.unmodifiableList(menus);
    }

    public boolean isNumberRange(int minNumber, int maxNumber) {
        return menus.size() >= minNumber && menus.size() <= maxNumber;
    }

    public boolean isDuplicate() {
        return menus.stream()
                .distinct()
                .count() != menus.size();
    }

    public boolean hasSameMenu(Menus otherMenus) {
        return this.menus.stream()
                .anyMatch(otherMenus.menus::contains);
    }
}
