public class GradeReport {
    public static void main(String[] args) {
        int[][] m = {
            {80, 70, 90},
            {60, 80, 70},
            {100, 90, 80}
        };

        int rows = m.length;
        int cols = m[0].length;

        int[] rowSum = new int[rows];
        int[] colSum = new int[cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                rowSum[i] += m[i][j];
                colSum[j] += m[i][j];
            }
        }

        for (int i = 0; i < rows; i++) {
            System.out.printf("Student %d Avg: %.2f", i + 1, (double) rowSum[i] / cols);
            System.out.print(i < rows - 1 ? " | " : "\n");
        }

        for (int j = 0; j < cols; j++) {
            System.out.printf("Subject %d Avg: %.2f", j + 1, (double) colSum[j] / rows);
            System.out.print(j < cols - 1 ? " | " : "\n");
        }
    }
}
