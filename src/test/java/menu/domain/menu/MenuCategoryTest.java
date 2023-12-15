package menu.domain.menu;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class MenuCategoryTest {
    @ParameterizedTest
    @ValueSource(strings = {"쌀곰국", "바질파스타", " ", "2"})
    void 존재하지_않는_메뉴인_경우_예외를_발생시킨다(String menuName) {
        assertThatThrownBy(() -> MenuCategory.of(menuName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 존재하지 않는 메뉴입니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"규동", "김밥", "동파육", "파인애플 볶음밥", "프렌치 토스트"})
    void 존재하는_메뉴인_경우_예외를_발생시키지_않는다(String menuName) {
        assertThatCode(() -> MenuCategory.of(menuName))
                .doesNotThrowAnyException();
    }
}
