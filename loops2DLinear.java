public class loops2DLinear {
    public static void main(String[] args) {
        // 2D array initialization
        int[][] mat = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
 
}
static boolean linearSearch(int mat[][],int rows,int cols,int key){
    // Placeholder implementation, always returns false
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            if (mat[i][j] == key) {
                return true; // Key found
            }
        }
    }
    return false;
}
}
