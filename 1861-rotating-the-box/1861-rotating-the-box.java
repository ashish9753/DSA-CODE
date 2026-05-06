class Solution {
    public char[][] rotateTheBox(char[][] boxGrid) {
        int r = boxGrid.length;
        int c = boxGrid[0].length;

        for(int i=0; i<r; i++){
            int p1 = i; int p2 = c-1;
            for(int j = c-1; j>= 0; j--){

                if(boxGrid[i][j] == '*'){
                    p2 = j -1;
                }
                else if(boxGrid[i][j] == '#'){
                    boxGrid[i][j] = '.';
                    boxGrid[p1][p2] = '#';
                    p2--;
                }
                
            }
        }
        // Step 2: Rotate
        char[][] result = new char[c][r];

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                result[j][r - 1 - i] = boxGrid[i][j];
            }
        }

        return result;
    }
}