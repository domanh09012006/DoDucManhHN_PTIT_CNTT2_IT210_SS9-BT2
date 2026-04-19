package org.example.bt2.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {
    @PostMapping("/add")
    public String addToCart(@RequestParam("productId") String productId, HttpSession session) {

        Object sessionCart = session.getAttribute("myCart");
        List<String> cart;
        if (sessionCart instanceof List<?> list) {
            // Ép kiểu an toàn sau khi đã kiểm tra
            cart = (List<String>) list;
        } else {
            cart = new ArrayList<>();
        }

        cart.add(productId);
        session.setAttribute("myCart", cart);

        return "redirect:/cart/checkout";
    }

    @GetMapping("/checkout")
    public String viewCheckout(HttpSession session, Model model) {

        Object sessionCart = session.getAttribute("myCart");
        List<String> cart = new ArrayList<>();

        if (sessionCart instanceof List<?> list) {
            cart = (List<String>) list;
        }
        if (cart.isEmpty()) {
            model.addAttribute("message", "Giỏ hàng của bạn đang trống!");
        } else {
            model.addAttribute("message", "Bạn có " + cart.size() + " sản phẩm.");
        }
        model.addAttribute("cartItems", cart);
        return "checkout-page";
    }
}