package menu;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import menu.controller.MenuController;
import menu.domain.recommender.CategorySelector;
import menu.domain.recommender.MenuSelector;
import menu.domain.recommender.MenusRecommender;
import menu.service.MenuService;
import menu.view.InputView;
import menu.view.OutputView;
import menu.view.Writer;

public class Application {
    public static void main(String[] args) {
        Writer writer = new Writer(System.out::print, System.out::println);
        InputView inputView = new InputView(Console::readLine, writer);
        OutputView outputView = new OutputView(writer);

        CategorySelector categorySelector = new CategorySelector(Randoms::pickNumberInRange);
        MenuSelector menuSelector = new MenuSelector(Randoms::shuffle);
        MenuService menuService = new MenuService(new MenusRecommender(categorySelector, menuSelector));

        MenuController controller = new MenuController(inputView, outputView, menuService);
        controller.run();
    }
}
