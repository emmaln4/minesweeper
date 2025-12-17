import java.util.Scanner;

public class minesweeper {
    static int[][] minefield;
    static boolean[][] revealed;
    
    final static int rows = 10;
    final static int cols = 10;
    final static int mines = 15;
    
    final static int empty   = 0;
    final static int mine    = -1;
    static boolean gameOver = false;
    
   public static void main (String[]args)  {
        minefield = new int[rows][cols];
        revealed = new boolean[rows][cols];
        
        placeMines();
        calculateNumbers();
        
        Scanner in = new Scanner(System.in);
        
        while (gameOver != true) {
        drawMineField2();
            drawMineField();
        
        
            System.out.println("enter row between 0-9: ");
            int r = in.nextInt(); 
            System.out.println("enter colomn between 0-9: ");
            int c = in.nextInt();
            
            if (r < 0 || r >= rows || c < 0 || c >= cols) {
                System.out.println("invalid coordinates");
                continue;
            }
            
            if (minefield[r][c] == mine) {
                revealed[r][c] = true;
                drawMineField();
                System.out.println("gameover, youve hit a bomb");
                gameOver = true;
            } else {
                revealSquare(r, c);
                if (checkWin()) {
                    drawMineField();
                    System.out.print("you won!");
                    gameOver = true;
                }
            }
        System.out.print("");
    }
    
    
  }
    
    static public void drawMineField() {
         for (int r = 0; r < rows; r++) {
        for (int c = 0; c < cols; c++) {
            if (!revealed[r][c]) {
                System.out.print(" ?");
            } else if (minefield[r][c] == mine) {
                System.out.print(" @");
            } else {
                System.out.print(" " + minefield[r][c]);
            }
        }
        System.out.println();
     }
        
    }
    static public void drawMineField2() {
         for (int r = 0; r < rows; r++) {
        for (int c = 0; c < cols; c++) {
            
                System.out.print(" " + minefield[r][c]);
            }
            System.out.println();
        }
        
     }
      
    
    static public void placeMines() { 
     int placed = 0;
        
        while (placed < mines) {
           int r = (int)(Math.random() * rows);
           int c = (int)(Math.random() * cols);
         
        if (minefield[r][c] != mine) {
            minefield[r][c] = mine;
            placed++;
        }
     }
    }
    
   static public void calculateNumbers() {
        for (int r = 0; r < rows; r++){
            for (int c = 0; c < cols; c++) {
                if (minefield[r][c] == mine) {
                    continue;
                }
        
        int count = 0;
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                int nr = dr + r;
                int nc = dc + c;
                
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                    if (minefield[nr][nc] == mine) {
                        count++;
                    }
                }
            }
            minefield[r][c] = count;
        }
      }
    }
  }
  
  static public void revealSquare(int r, int c) {
      if (r < 0 || r >= rows || c < 0 || c >= cols) {
          return;
      }
      
      if (revealed[r][c]) {
          return;
     }
      
      revealed[r][c] = true;
      
      if (minefield[r][c] != empty) {
          return;
      }
      
      for (int dr = -1; dr <= 1; dr++) {
          for (int dc = -1; dc <= 1; dc++) {
              if (dr != 0 || dc != 0) {
                  revealSquare(r + dr, c + dc);
              }
          }
      }
  }
  
  static public boolean checkWin() {
      int revealedCount = 0;
      
      for (int r = 0; r < rows; r++) {
          for (int c = 0; c < cols; c++) {
              if (revealed[r][c] && minefield[r][c] != mine) {
                  revealedCount++;
              }
          }
      }
      return revealedCount == (rows * cols - mines);
  }
}