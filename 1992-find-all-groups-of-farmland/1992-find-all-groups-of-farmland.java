
import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {

        List<int[]> list = new ArrayList<>();

        for (int i = 0; i < land.length; i++) {
            for (int j = 0; j < land[0].length; j++) {

                if (land[i][j] == 1) {

                    // Check whether this is the top-left corner
                    if (i > 0 && land[i-1][j] == 1) continue;
                    if (j > 0 && land[i][j-1] == 1) continue;

                    int r = i;
                    int c = j;

                    // Find bottom row
                    while (r + 1 < land.length && land[r+1][j] == 1) {
                        r++;
                    }

                    // Find right column
                    while (c + 1 < land[0].length && land[i][c+1] == 1) {
                        c++;
                    }

                    list.add(new int[]{i, j, r, c});
                }
            }
        }

        return list.toArray(new int[list.size()][]);
    }
}
