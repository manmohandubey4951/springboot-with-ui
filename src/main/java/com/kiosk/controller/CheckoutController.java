package com.kiosk.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CheckoutController {
	@GetMapping("/visitor-checkout")
    public String visitorCheck() {
        return "checkout.html";  // Spring will load it from /static/
    }

}
