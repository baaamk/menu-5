package menu.controller;

import menu.domain.coach.AvoidableMenus;
import menu.domain.coach.Coach;
import menu.domain.coach.Coaches;
import menu.service.MenuService;
import menu.view.InputView;
import menu.view.OutputView;

import java.util.List;
import java.util.stream.Collectors;

public class MenuController {
    private final InputView inputView;
    private final OutputView outputView;
    private final MenuService menuService;

    public MenuController(InputView inputView, OutputView outputView, MenuService menuService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.menuService = menuService;
    }

    public void run() {
        Coaches coaches = menuService.getCoaches(inputView.readCoachNames());
        List<AvoidableMenus> avoidableMenus = coaches.getCoaches().stream()
                .map(this::getAvoidableMenus)
                .collect(Collectors.toList());
    }

    private AvoidableMenus getAvoidableMenus(Coach coach) {
        List<String> avoidableMenuNames = inputView.readAvoidableMenus(coach.getName());
        return menuService.getAvoidableMenus(coach, avoidableMenuNames);
    }
}
