class Solution {
    public boolean isValidSudoku(char[][] board) {
      
        Set<String> seen = new HashSet<>();
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char v = board[r][c];
                if (v == '.') continue;
                if (!seen.add(v + " row " + r)
                        || !seen.add(v + " col " + c)
                        || !seen.add(v + " box " + (r / 3) + "-" + (c / 3))) {
                    return false;
                }
            }
        }
        return true;
 
    }
}