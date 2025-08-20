import java.util.*;

class CheckersBoard {
  private int[][] contents;
  o
  public CheckersBoard() {
      int[][] arr = {                 
    {1, 0, 1, 0, 1, 0, 1, 0}, 
    {0, 1, 0, 1, 0, 1, 0, 1}, 
    {1, 0, 1, 0, 1, 0, 1, 0}, 
    {0, 0, 0, 0, 0, 0, 0, 0}, 
    {0, 0, 0, 0, 0, 0, 0, 0}, 
    {0, 2, 0, 2, 0, 2, 0, 2}, 
    {2, 0, 2, 0, 0, 0, 2, 0}, 
    {0, 2, 0, 2, 0, 2, 0, 2}  
      };
    contents = arr;  
  }
  public int get (int x, int y) {
  if (x < 0 || x > 7 || y < 0 || y > 7) {
   return 0; 
  } else {
   return contents[x][y]; 
  }
}
  
  public int count(int color) {
    int count = 0;
    for(int i=0; i<contents.length; i++) {
      for(int j=0; j<contents[i].length; j++) {
        if(contents[i][j]==color) {
          count++;
        }
      }
      
    }return count;
  }

  public boolean move(int x1, int y1, int x2, int y2) {
    int piece = contents[y1][x1];
    if (piece ==BLACK) {
      if(((x1+1)==x2 && (y1+1)==y2  && get(x2,y2)==EMPTY) || ((x1-1)==x2 && (y1+1)==y2  && get(x2,y2)==EMPTY)) {
        contents[y2][x2]=piece;
        contents[y1][x1]=0;
        return true;
      }
      else if (((x1+2)==x2 && (y1+2)==y2  && get(x2,y2)==RED && get(x1+2,y1+2)== EMPTY && get(x1+2,y1+2)== EMPTY) || ((x1-2)==x2 && (y1+2)==y2  && get(x2,y2)==RED && get(x1+2,y1+2)== EMPTY && get(x1+2,y1+2)== EMPTY)) {
        contents[y2][x2] = piece;
        contents[y1][x1]=0;
        contents[y1+1][x1+1] =0;
        return move(x2, y2, x2 + 2, y2 + 2) || move(x2,y2, x2-2, y2-2);
    }
    } else if (piece ==RED) {
       if(((x1-1)==x2 && (y1-1)==y2  && get(x2,y2)==EMPTY) || ((x1+1)==x2 && (y1-1)==y2  && get(x2,y2)==EMPTY)) {
        contents[y2][x2]=piece;
        contents[y1][x1]=0;
        return true;
      }
      else if (((x1-2)==x2 && (y1-2)==y2  && get(x2,y2)==BLACK && get(x1+2,y1+2)== EMPTY && get(x1+2,y1+2)== EMPTY) || ((x1+2)==x2 && (y1-2)==y2  && get(x2,y2)==BLACK && get(x1+2,y1+2)== EMPTY && get(x1+2,y1+2)== EMPTY)) {
        contents[y2][x2] = piece;
        contents[y1][x1]=0;
        contents[y1+1][x1+1] =0;
        return move(x2, y2, x2 + 2, y2 + 2) || move(x2,y2, x2-2, y2-2);
    }
    }
      return false;
    
  }
  
  
  
  public void diaplay() {
    for(int i=0; i<contents.length; i++) {
      for(int j=0; j<contents[i].length; j++) {
        System.out.print(contents[i][j] + " ");

  }System.out.println();
  
}
 
  
}
}
