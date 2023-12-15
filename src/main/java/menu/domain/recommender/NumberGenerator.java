package menu.domain.recommender;

@FunctionalInterface
public interface NumberGenerator {
    int generateNumber(int startInclusive, int endInclusive);
}
