package Practice;
import java.util.Scanner;


public class LLK {
    static int[][] map = {
            {1, 2, 4, 4, 5},
            {1, 2, 3, 3, 5},
            {6, 7, 8, 9, 6},
            {7, 8, 9, 1, 2},
            {3, 4, 5, 6, 7},
            {8, 9, 1, 2, 3},
    };
    static int maxRow = map.length;
    static int maxCol = map[0].length;

    public static void main(String[] args) {
        drawMap();
        mainUpdate();
        System.out.println();
        drawMap();
    }

    static void drawMap() {
        System.out.println("当前游戏地图：");
        for (int i = 0; i < maxRow; i++) {
            for (int j = 0; j < maxCol; j++) {
                if (map[i][j] == 0) {
                    System.out.print(" " + " ");
                } else
                    System.out.print(map[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void clear(int row1, int col1, int row2, int col2) {
        map[row1][col1] = 0;
        map[row2][col2] = 0;
    }

    public static boolean isHorizontalLine(int row1, int col1, int row2, int col2) {
        if (row1 != row2) {
            return false;
        }
        if (col1 > col2) {
            int temp = col1;
            col1 = col2;
            col2 = temp;
        } else if (row1 + 1 == row2) {
            return true;
        }
        for (int i = col1 + 1; i < col2; i++) {
            if (map[row1][i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isVerticalLine(int row1, int col1, int row2, int col2) {
        if (col1 != col2) {
            return false;
        }
        if (row1 > row2) {
            int temp = row1;
            row1 = row2;
            row2 = temp;
        } else if (col1 + 1 == col2) {
            return true;
        }
        for (int i = row1 + 1; i < row2; i++) {
            if (map[i][col1] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void mainUpdate() {
        System.out.println("请输入四个数，代表两个位置进行消除");
        Scanner sc = new Scanner(System.in);
        int row1 = sc.nextInt() - 1;
        int col1 = sc.nextInt() - 1;
        int row2 = sc.nextInt() - 1;
        int col2 = sc.nextInt() - 1;

        if (map[row1][col1] == map[row2][col2]) {
            if (isHorizontalLine(row1, col1, row2, col2)) {
                clear(row1, col1, row2, col2);
                System.out.println("消除成功");
            } else {
                System.out.println("不能消除");
            }
            if (isVerticalLine(row1, col1, row2, col2)) {
                clear(row1, col1, row2, col2);
                System.out.println("消除成功");
            } else {
                System.out.println("不能消除");
                return;
            }
        }
    }
}

