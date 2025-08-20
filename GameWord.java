import java.util.*;
class GameWord {
  private String contents;
  public static final int RIGHT =1,DOWN=1;
  public GameWord(String word) {
    contents = word;
  }
  
  public String reverse(){
    String reversed = "";
    for (int i=contents.length()-1; i>=0; i--) {
     reversed += contents.charAt(i);
    }
      return reversed.toLowerCase();
  }
  
  public boolean anagram(GameWord otherword) {
    return anagram(otherword.contents);
  }
  
  public boolean anagram(String otherword) {
    char []arr1 = contents.toCharArray();
    char []arr2 = otherword.toCharArray();
    Arrays.sort(arr1);
    Arrays.sort(arr2);
    if (Arrays.equals(arr1,arr2)) {
      return true;
    }
    return false;
    
  }
  
  public int pointValue(int x, int y, int direction) {
    int[][] arr = {   // the entire scrabble board as numbers
          {1, 0, 0, 2, 0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 1},
          {0, 3, 0, 0, 0, 4, 0, 0, 0, 4, 0, 0, 0, 3, 0},
          {0, 0, 3, 0, 0, 0, 2, 0, 2, 0, 0, 0, 3, 0, 0},
          {2, 0, 0, 3, 0, 0, 0, 2, 0, 0, 0, 3, 0, 0, 2},
          {0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0},
          {0, 4, 0, 0, 0, 4, 0, 0, 0, 4, 0, 0, 0, 4, 0},
          {0, 0, 2, 0, 0, 0, 2, 0, 2, 0, 0, 0, 2, 0, 0},
          {1, 0, 0, 2, 0, 0, 0, 3, 0, 0, 0, 2, 0, 0, 1},
          {0, 0, 2, 0, 0, 0, 2, 0, 2, 0, 0, 0, 2, 0, 0},  
          {0, 4, 0, 0, 0, 4, 0, 0, 0, 4, 0, 0, 0, 4, 0},  
          {0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0},  
          {2, 0, 0, 3, 0, 0, 0, 2, 0, 0, 0, 3, 0, 0, 2},  
          {0, 0, 3, 0, 0, 0, 2, 0, 2, 0, 0, 0, 3, 0, 0},  
          {0, 3, 0, 0, 0, 4, 0, 0, 0, 4, 0, 0, 0, 3, 0},  
          {1, 0, 0, 2, 0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 1}   
      }; 
    String pts1 = "EAIONRTLSU";
    String pts2 = "DG";
    String pts3 = "BCMP";
    String pts4 = "FHVWY";
    String pts5 = "K";
    String pts8 = "JX";
    String pts10 = "QZ";
    int totalPoints = 0;
    int wordMultiply = 1;
    for(char c : contents.toCharArray()) {
      if (pts1.contains("" + c)) {
        totalPoints+=1;
        if (arr[x][y] ==1) {
          wordMultiply*=3;
        }
        if (arr[x][y] ==2) {
          totalPoints+=1;
        }
        if (arr[x][y] == 3) {
              wordMultiply *= 2;
          }
        if (arr[x][y] == 4) {
              totalPoints += 2;
          }
      } else if (pts2.contains("" + c)) {
        totalPoints+=2;
        if (arr[x][y] ==1) {
          wordMultiply*=3;
        }
        if (arr[x][y] ==2) {
          totalPoints+=2;
        }
        if (arr[x][y] == 3 || arr[x][y] == 5) {
              wordMultiply *= 2;
          }
        if (arr[x][y] == 4) {
              totalPoints += 4;
          }
      }  else if (pts3.contains("" + c)) {
        totalPoints+=3;
        if (arr[x][y] ==1) {
          wordMultiply*=3;
        }
        if (arr[x][y] ==2) {
          totalPoints+=3;
        }
        if (arr[x][y] == 3 || arr[x][y] == 5) {
              wordMultiply *= 2;
          }
        if (arr[x][y] == 4) {
              totalPoints += 6;
          }
      } else if (pts4.contains("" + c)) {
        totalPoints+=4;
                if (arr[x][y] ==1) {
          wordMultiply*=3;
        }
        if (arr[x][y] ==2) {
          totalPoints+=4;
        }
        if (arr[x][y] == 3 || arr[x][y] == 5) {
              wordMultiply *= 2;
          }
        if (arr[x][y] == 4) {
              totalPoints += 8;
          }
      } else if (pts5.contains("" + c)) {
        totalPoints+=5;
        if (arr[x][y] ==1) {
          wordMultiply*=3;
        }
        if (arr[x][y] ==2) {
          totalPoints+=5;
        }
        if (arr[x][y] == 3 || arr[x][y] == 5) {
              wordMultiply *= 2;
          }
        if (arr[x][y] == 4) {
              totalPoints += 10;
          }
      } else if (pts8.contains("" + c)) {
        totalPoints+=8;
        if (arr[x][y] ==1) {
          wordMultiply*=3;
        }
        if (arr[x][y] ==2) {
          totalPoints+=8;
        }
        if (arr[x][y] == 3 ) {
              wordMultiply *= 2;
          }
        if (arr[x][y] == 4) {
              totalPoints += 16;
          }
      } else {
        totalPoints+=10;
        if (arr[x][y] ==1) {
          wordMultiply*=3;
        }
        if (arr[x][y] ==2) {
          totalPoints+=10;
        }
        if (arr[x][y] == 3) {
              wordMultiply *= 2;
          }
        if (arr[x][y] == 4) {
              totalPoints += 20;
          }
      }
      if (direction==RIGHT) {
        x++;
      } else if (direction==DOWN) {
        y++;
      }
    }
    return (totalPoints*wordMultiply);
    
    
  }
  
  public ArrayList<String> permutations() {
    
    ArrayList<String>ans = new ArrayList<>();
    permutations("", contents, ans);
    ans = new ArrayList<>(new HashSet<>(ans));
    return ans;
  }
  public static void permutations(String ans, String word, ArrayList<String>result) {
      if(word.length()==0) {
      result.add(ans);
      
    } else {
      for(int i=0; i<word.length(); i++) {
        String word2 = word.substring(0,i) + word.substring(i+1);
        permutations(ans + word.charAt(i), word2,result);
      }
    }
  }
  
  @Override
  public String toString() {
      return contents;
  }
  
  
  
  
  
}