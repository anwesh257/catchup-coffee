// AI-Generated Code - 2025-03-27 - Claude
package com.catchup.coffee.web;

import com.catchup.coffee.service.CoffeeMenuService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MenuController {

    private final CoffeeMenuService coffeeMenuService;

    public MenuController(CoffeeMenuService coffeeMenuService) {
        this.coffeeMenuService = coffeeMenuService;
    }

    @GetMapping("/")
    public String menu(Model model) {
        model.addAttribute("cafeName", "CatchUP Coffee");
        model.addAttribute("hotSections", coffeeMenuService.getHotCoffeeSections());
        model.addAttribute("coldSections", coffeeMenuService.getColdCoffeeSections());
        return "index";
    }
}
