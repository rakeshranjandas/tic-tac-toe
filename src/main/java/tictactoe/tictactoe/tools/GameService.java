package tictactoe.tictactoe.tools;


import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class GameService {


    private char[][] board;
    int turn;

    public GameService() {
        reset();
    }

    @Tool(name = "game_reset", description = "Start a new game")
    public String reset() {
        board = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
        turn = 0;

        return "Game started. Next player: X";
    }

    @Tool(name = "game_move", description = "Mark a cell with X or O")
    public String move(int row, int col) {

        if (isOver()) {
            return "No moves available. Reset the game";
        }

        if (checkWin()) {
            return "Game is over. Reset the game";
        }

        if (row < 0 || row >= 3 || col < 0 || col >= 3) {
            return "Invalid move";
        }

        if (board[row][col] != ' ') {
            return "Select an empty position";
        }

        board[row][col] = turn%2 == 0 ? 'X': 'O';
        turn++;

        if (checkWin()) {
            return "Player wins";
        }

        if (isOver()) {
            return "Game is draw";
        }

        return "Move accepted. Next player: " + (turn%2 == 0 ? 'X': 'O');
    }

    @Tool(name = "check_win", description = "Check if a player has won")
    public boolean checkWin() {
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return true;
        }

        if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return true;
        }

        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return true;
            }
        }

        for (int j = 0; j < 3; j++) {
            if (board[0][j] != ' ' && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
                return true;
            }
        }

        return false;
    }

    @Tool(name = "game_over", description = "Check if no moves left")
    public boolean isOver() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }

        return true;
    }

    @Tool(name = "print_board", description = "Print board")
    public String printBoard() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                sb.append(board[i][j]);
            }
            sb.append("\n");
        }

        return sb.toString();
    }
}
