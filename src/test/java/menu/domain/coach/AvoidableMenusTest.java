package menu.domain.coach;

import menu.domain.menu.Menu;
import menu.domain.menu.MenuCategory;
import menu.domain.menu.Menus;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class AvoidableMenusTest {
    @ParameterizedTest
    @MethodSource("provideUnValidMenus")
    void 못_먹는_메뉴의_개수가_0에서_2개가_아니라면_예외를_발생시킨다(List<Menu> menus) {
        assertThatThrownBy(() -> new AvoidableMenus(new Coach("코치"), new Menus(menus)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 못 먹는 메뉴는 0 개에서 2 개 사이여야 합니다.");
    }

    private static List<List<Menu>> provideUnValidMenus() {
        return List.of(
                List.of(MenuCategory.of("규동"), MenuCategory.of("김밥"),
                        MenuCategory.of("동파육"), MenuCategory.of("파인애플 볶음밥"))
        );
    }

    @ParameterizedTest
    @MethodSource("provideValidMenus")
    void 못_먹는_메뉴의_개수가_0에서_2개라면_예외를_발생시키지_않는다(List<Menu> menus) {
        assertThatCode(() -> new AvoidableMenus(new Coach("코치"), new Menus(menus)))
                .doesNotThrowAnyException();
    }

    private static List<List<Menu>> provideValidMenus() {
        return List.of(
                List.of(MenuCategory.of("규동"), MenuCategory.of("김밥")),
                List.of(MenuCategory.of("규동")),
                List.of()
        );
    }
}
