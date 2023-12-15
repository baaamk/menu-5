package menu.domain.coach;

import menu.domain.coach.Coach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CoachTest {
    @ParameterizedTest
    @ValueSource(strings = {"낙", "내이름뭐게", " ", ""})
    void 코치_이름이_2에서_4_글자가_아니라면_예외를_발생시킨다(String name) {
        assertThatThrownBy(() -> new Coach(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 코치 이름은 2~4 글자 이어야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"낙헌", "이낙헌", "이낙헌짱"})
    void 코치_이름이_2에서_4_글자라면_예외를_발생시키지_않는다(String name) {
        assertThatCode(() -> new Coach(name))
                .doesNotThrowAnyException();
    }
}
