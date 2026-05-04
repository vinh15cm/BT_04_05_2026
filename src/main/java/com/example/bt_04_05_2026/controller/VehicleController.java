package com.example.bt_04_05_2026.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping
public class VehicleController {
@RequestMapping
    public String index(Model model) {
    return "index";
}
@RequestMapping
public String search(Model model) {
    return "search";
}
@RequestMapping
public String search(Model model , HttpServletRequest request) {
    return "search2";
}
}
