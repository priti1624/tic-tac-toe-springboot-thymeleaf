package com.example.tictactoegame.controller;

import com.example.tictactoegame.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class GameController {

    @Autowired
    private GameService gameService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/game")
    public String game(Model model) {
        model.addAttribute("game", gameService.getGame());
        return "game";
    }

    @PostMapping("/move")
    public String makeMove(@RequestParam int row, @RequestParam int col, Model model) {
        gameService.makeMove(row, col);
        model.addAttribute("game", gameService.getGame());
        return "game";
    }

    @PostMapping("/reset")
    public String resetGame(Model model) {
        gameService.resetGame();
        model.addAttribute("game", gameService.getGame());
        return "game";
    }
}
