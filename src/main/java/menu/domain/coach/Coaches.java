package menu.domain.coach;

import menu.domain.coach.Coach;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Coaches {
    private static final int MINIMUM_NUMBER_OF_COACHES = 2;
    private static final int MAXIMUM_NUMBER_OF_COACHES = 5;

    private final List<Coach> coaches;

    public Coaches(List<Coach> coaches) {
        this.coaches = new ArrayList<>(coaches);
        validateNumberOfCoaches();
    }

    private void validateNumberOfCoaches() {
        if (coaches.size() < MINIMUM_NUMBER_OF_COACHES || coaches.size() > MAXIMUM_NUMBER_OF_COACHES) {
            throw new IllegalArgumentException(
                    String.format("[ERROR] 코치는 %d 명에서 %d 명 사이여야 합니다.",
                            MINIMUM_NUMBER_OF_COACHES, MAXIMUM_NUMBER_OF_COACHES));
        }
    }

    public List<Coach> getCoaches() {
        return Collections.unmodifiableList(coaches);
    }
}
