package com.example.testMvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

@Controller
public class TestController {
    @GetMapping("/gugudan")
    public String printGugu(Model model) {
        List<Integer> danList = new ArrayList<>();
        for (int dan = 2; dan <= 9; dan++) {
            danList.add(dan);
        }
        List<Integer> guguRange = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            guguRange.add(i);
        }
        model.addAttribute("danList", danList);
        model.addAttribute("guguRange", guguRange);
        return "articles/gugu";

    }

}
