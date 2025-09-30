class loops2D {
    public static void main(String[] args) {
        // 2D array initialization
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        // Loop through the 2D array
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                // Print each element
                System.out.print(arr[i][j] + " ");
            }
            // Print a new line after each row
            System.out.println();
        }
        // Print the length of the 2D array
        System.out.println("Length of the 2D array: " + arr.length);
        // Print the length of the first row
        System.out.println("Length of the first row: " + arr[0].length);

        // Print the length of the second row
        System.out.println("Length of the second row: " + arr[1].length);
        // Print the length of the third row
        System.out.println("Length of the third row: " + arr[2].length);
    }


    // Method to print a 2D array
    public static void print2DArray(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Method to get the length of a specific row in a 2D array
    public static int getRowLength(int[][] array, int rowIndex) {
        if (rowIndex < 0 || rowIndex >= array.length) {
            throw new IndexOutOfBoundsException("Row index out of bounds");
        }

        return array[rowIndex].length;

    }
}
