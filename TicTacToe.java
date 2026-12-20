import java.util.Scanner;

class Game {
    char[][] board = new char[3][3];
    static char currentPlayer = 'X';
    int row, col;
    int moves = 0;
    Scanner s = new Scanner(System.in);

    public void startgame() {

        // Initialize board with 0
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                board[i][j] = '0';
            }
        }

        while(moves < 9) {
            displayboard();

            System.out.println("Player " + currentPlayer);
            System.out.println("Enter row (0-2):");
            int row = s.nextInt();

            System.out.println("Enter column (0-2):");
            int col = s.nextInt();

            if(checkMove(row, col)) {
                board[row][col] = currentPlayer;
                moves++;

                if(checkWinner()) {
                    displayboard();
                    System.out.println(currentPlayer + " WINS!");
                    break;
                }

                switchPlayer();
            }
            else {
                System.out.println("Invalid move! Try again.");
            }
        }

        if(moves == 9 && !checkWinner()) {
            displayboard();
            System.out.println("MATCH DRAW!");
        }
    }

    public void displayboard() {
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean checkMove(int row, int col) {
        if(row >= 0 && row < 3 && col >= 0 && col < 3) {
            if(board[row][col] == '0') {
                return true;
            }
        }
        return false;
    }

    public boolean checkWinner() {
        for(int i = 0; i < 3; i++) {
            if(board[i][0] == board[i][1] &&
                board[i][1] == board[i][2] &&
                board[i][0] != '0') {
                return true;
            }
        }

        for(int j = 0; j < 3; j++) {
            if(board[0][j] == board[1][j] &&
                board[1][j] == board[2][j] &&
                board[0][j] != '0') {
                return true;
            }
        }

        if(board[0][0] == board[1][1] &&
            board[1][1] == board[2][2] &&
            board[0][0] != '0') {
            return true;
        }

        if(board[0][2] == board[1][1] &&
            board[1][1] == board[2][0] &&
            board[0][2] != '0') {
            return true;
        }

        return false;
    }

    public void switchPlayer() {
        if(currentPlayer == 'X') {
            currentPlayer = 'O';
        }
        else {
            currentPlayer = 'X';
        }
    }
}

class TicTacToe {
    public static void main(String[] args) {
        Game obj = new Game();
        obj.startgame();
    }
}