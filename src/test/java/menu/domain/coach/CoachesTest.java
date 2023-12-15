package menu.domain.coach;

import menu.domain.coach.Coach;
import menu.domain.coach.Coaches;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CoachesTest {
    @ParameterizedTest
    @MethodSource("provideUnValidCoaches")
    void 코치의_수가_2명_이상_5명_이하가_아니라면_예외를_발생시킨다(List<Coach> menuName) {
        assertThatThrownBy(() -> new Coaches(menuName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 코치는 2 명에서 5 명 사이여야 합니다.");
    }

    private static List<List<Coach>> provideUnValidCoaches() {
        return List.of(
                List.of(),
                List.of(new Coach("코치1")),
                List.of(new Coach("코치1"), new Coach("코치2"), new Coach("코치3"),
                        new Coach("코치4"), new Coach("코치5"), new Coach("코치6"))
        );
    }

    @ParameterizedTest
    @MethodSource("provideValidCoaches")
    void 코치의_수가_2명_이상_5명_이하라면_예외를_발생시키지_않는다(List<Coach> menuName) {
        assertThatCode(() -> new Coaches(menuName))
                .doesNotThrowAnyException();
    }

    private static List<List<Coach>> provideValidCoaches() {
        return List.of(
                List.of(new Coach("코치1"), new Coach("코치2")),
                List.of(new Coach("코치1"), new Coach("코치2"), new Coach("코치3")),
                List.of(new Coach("코치1"), new Coach("코치2"), new Coach("코치3"),
                        new Coach("코치4"), new Coach("코치5"))
        );
    }
}
