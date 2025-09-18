package com.example.tictactoegame.service;

import com.example.tictactoegame.model.Game;
import org.springframework.stereotype.Service;

@Service
public class GameService {

    private Game game = new Game();

    public Game getGame() {
        return game;
    }

    public void resetGame() {
        game = new Game();
    }

    public boolean makeMove(int row, int col) {
        if (game.getBoard()[row][col] == '\u0000' && game.getStatus().equals("IN_PROGRESS")) {
            game.getBoard()[row][col] = game.getCurrentPlayer();

            if (checkWinner(game.getCurrentPlayer())) {
                game.setStatus("Player " + game.getCurrentPlayer() + " Wins!");
            } else if (isBoardFull()) {
                game.setStatus("Draw");
            } else {
                game.switchPlayer();
            }
            return true;
        }
        return false;
    }

    private boolean checkWinner(char player) {
        char[][] b = game.getBoard();
        // Rows & Columns
        for (int i = 0; i < 3; i++) {
            if ((b[i][0] == player && b[i][1] == player && b[i][2] == player) ||
                    (b[0][i] == player && b[1][i] == player && b[2][i] == player)) {
                return true;
            }
        }
        // Diagonals
        return (b[0][0] == player && b[1][1] == player && b[2][2] == player) ||
                (b[0][2] == player && b[1][1] == player && b[2][0] == player);
    }

    private boolean isBoardFull() {
        for (char[] row : game.getBoard()) {
            for (char cell : row) {
                if (cell == '\u0000') return false;
            }
        }
        return true;
    }
}
