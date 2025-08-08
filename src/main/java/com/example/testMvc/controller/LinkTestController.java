package com.example.testMvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LinkTestController {

    @GetMapping("/main")
    public String main() {
        return "articles/main";
    }

    @GetMapping("/articles/list")
    public String listAll() {
        return "articles/list_all";
    }

    @GetMapping("/articles/{id}")
    public String listOne(@PathVariable int id, Model model) {
        model.addAttribute("id", id);
        return "articles/list_one";
    }

    @GetMapping("/articles/create")
    public String create(@RequestParam String name,
                         @RequestParam int weight,
                         @RequestParam int height,
                         Model model) {
        model.addAttribute("name", name);
        model.addAttribute("weight", weight);
        model.addAttribute("height", height);
        return "articles/new";
    }

    @GetMapping("/articles/update")  // POST → GET으로 처리
    public String updateOk() {
        return "articles/update_ok";
    }

    @GetMapping("/articles/{id}/update")
    public String updateForm(@PathVariable int id, Model model) {
        model.addAttribute("id", id);
        return "articles/update";
    }

    @GetMapping("/articles/{id}/delete")
    public String delete(@PathVariable int id, Model model) {
        model.addAttribute("id", id);
        model.addAttribute("commentId", null);
        return "articles/delete_ok";
    }

    @GetMapping("/articles/{id}/articleComment")  // POST → GET으로 처리
    public String commentView(@PathVariable int id, Model model) {
        model.addAttribute("id", id);
        return "articles/comment_view";
    }

    @GetMapping("/articles/{id}/articleComments/{commentId}/delete")  // POST → GET으로 처리
    public String deleteComment(@PathVariable int id,
                                @PathVariable int commentId,
                                Model model) {
        model.addAttribute("id", id);
        model.addAttribute("commentId", commentId);
        return "articles/delete_ok";
    }


}

