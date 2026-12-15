class Solution {
    public boolean isValidSudoku(char[][] board) {
        int[] dup = new int[9];
        for (int i = 1; i < board.length; i = i + 3) {
            for (int j = 1; j < board[0].length; j = j + 3) {
                // (i , j) is the coordinate of center
                Arrays.fill(dup, 0);
                int ii = i - 1;
                while (ii <= i + 1) {
                    int jj = j - 1;
                    while (jj <= j + 1) {
                        char cur = board[ii][jj];
                        if (cur != '.') {
                            if (dup[cur - '1'] != 0) {
                                return false;
                            }
                            dup[cur - '1']++;
                        }
                        jj++;
                    }
                    ii++;
                }
            }
        }
        for (int i = 0; i < board.length; i++) {
            Arrays.fill(dup, 0);
            for (int j = 0; j < board[0].length; j++) {
                char cur = board[i][j];
                if (cur != '.') {
                    if (dup[cur - '1'] != 0) {
                        return false;
                    }
                    dup[cur - '1']++;
                }
            }
        }
        for (int j = 0; j < board[0].length; j++) {
            Arrays.fill(dup, 0);
            for (int i = 0; i < board.length; i++) {
                char cur = board[i][j];
                if (cur != '.') {
                    if (dup[cur - '1'] != 0) {
                        return false;
                    }
                    dup[cur - '1']++;
                }
            }
        }
        return true;
    }
}
