package menu.domain.recommender;

import camp.nextstep.edu.missionutils.Randoms;
import menu.domain.menu.MenuCategory;

import java.util.List;
import java.util.Map;
import java.util.function.IntSupplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CategorySelector {
    private static final int MIN_CATEGORY_NUMBER = 1;
    private static final int MAX_CATEGORY_NUMBER = 5;
    private static final Map<Integer, MenuCategory> CATEGORY_NUMBER = Map.of(
            1, MenuCategory.JAPANESE,
            2, MenuCategory.KOREAN,
            3, MenuCategory.CHINESE,
            4, MenuCategory.ASIAN,
            5, MenuCategory.WESTERN
    );

    private final NumberGenerator numberGenerator;

    public CategorySelector(NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
    }

    public List<MenuCategory> selectCategories(int numberOfCategories) {
        return Stream.generate(() -> numberGenerator.generateNumber(MIN_CATEGORY_NUMBER, MAX_CATEGORY_NUMBER))
                .limit(numberOfCategories)
                .map(CATEGORY_NUMBER::get)
                .collect(Collectors.toList());
    }
}
