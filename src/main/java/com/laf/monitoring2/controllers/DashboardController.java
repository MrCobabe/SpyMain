package com.laf.monitoring2.controllers;


import com.laf.monitoring2.ScreenshotStore;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
private final ScreenshotStore store;

public DashboardController(final ScreenshotStore store) {
    this.store = store;
}
    @GetMapping("/dashboard")
    public String Dashboard(Model model) {
    model.addAttribute("studentIds", store.getLatestScreenshots().keySet());
        return "Dashboard";
    }
}
