package menu.domain.coach;

import java.util.Objects;

public final class Coach {
    private static int MIN_NAME_LENGTH = 2;
    private static int MAX_NAME_LENGTH = 4;

    private final String name;

    public Coach(String name) {
        validateName(name);
        this.name = name;
    }

    private void validateName(String name) {
        if (name.length() < MIN_NAME_LENGTH || name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(
                    String.format("[ERROR] 코치 이름은 %d~%d 글자 이어야 합니다.", MIN_NAME_LENGTH, MAX_NAME_LENGTH));
        }
    }

    public String getName() {
        return name;
    }
}
