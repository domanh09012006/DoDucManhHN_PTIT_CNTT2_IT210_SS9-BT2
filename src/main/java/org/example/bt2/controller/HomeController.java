package org.example.bt2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/public")
public class HomeController {

    @GetMapping("/home")
    public String homePage(
            @CookieValue(value = "guest_name", defaultValue = "Khách lạ") String guestName,
            Model model) {

        String welcomeMsg = guestName.equals("Khách lạ")
                ? "Chào khách lạ!"
                : "Chào mừng " + guestName + " trở lại!";

        model.addAttribute("msg", welcomeMsg);
        return "home-page";
    }
}