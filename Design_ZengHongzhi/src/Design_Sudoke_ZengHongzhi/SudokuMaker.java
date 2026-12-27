package Design_Sudoke_ZengHongzhi;

import java.util.Random;
/*生成随机数独
 * 流程：
 * 1.生成9*9空白数独数组
 * 2.随机往数独数组填数
 * 3.DFS生成数独标准解（即数独数组81个格子都填满数字）
 * 4.先挖n个空，对挖完空的数独进行求解（全部）
 * 5.将所有解与标准解进行对比，将不一样的地方记录下。这些地方不允许被被挖空
 */
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class SudokuMaker {
    private int[][] Arr; // 初始数独数组
    private int[][] Sudoku; // 生成的数独游戏数组
    private int[][] Answer; // 数独的标准解
    private int[][] Game; // 最终游戏数组

    // 主函数，用于测试
    public static void main(String arg[]) {
        new SudokuMaker(1);
    }

    // 构造函数，生成数独游戏
    public SudokuMaker(int grade) {
        this.Arr = new int[9][9]; // 初始化初始数独数组
        this.Sudoku = new int[9][9]; // 初始化数独游戏数组
        this.Answer = new int[9][9]; // 初始化数独的标准解数组
        rand(); // 随机填充一些数到初始数独数组中
        DFS(Arr, 0, false); // 使用深度优先搜索生成数独的标准解
        diger(grade); // 挖空一定数量的格子，生成最终的游戏数组

        // 保存题目到文件
        saveToFile("sudoku_puzzle.txt", Sudoku);
        // 保存答案到文件
        saveToFile("sudoku_answer.txt", Answer);
    }

 // 随机填充一些数到初始数独数组中
    private void rand() {
        int t = 0; // 用于计数填充的格子数量
        int x, y, num; // x和y是数组的行和列索引，num是要填充的数字
        while (t < 15) { // 随机填充15个格子
            x = new Random().nextInt(9); // 随机生成一个0到8之间的整数作为列索引
            y = new Random().nextInt(9); // 随机生成一个0到8之间的整数作为行索引
            num = new Random().nextInt(9) + 1; // 随机生成一个1到9之间的整数作为要填充的数字
            if (Arr[y][x] == 0) { // 如果当前位置的数组元素为0，即该位置未被填充
                if (isTrue(Arr, x, y, num)) { // 调用isTrue方法检查当前数字是否可以填充到当前位置
                    Arr[y][x] = num; // 如果可以，将数字填充到数组中
                    ++t; // 填充的格子数量加1
                }
            }
        }
    }

 // 判断在给定位置填入数字num是否合法
    public static boolean isTrue(int arr[][], int x, int y, int num) {
        // 检查3x3子网格中是否已存在相同的数字
        for (int i = (y / 3) * 3; i < (y / 3 + 1) * 3; ++i) {
            for (int j = (x / 3) * 3; j < (x / 3 + 1) * 3; ++j) {
                if (arr[i][j] == num) {
                    return false; // 如果在子网格中找到了相同的数字，则返回false，表示不合法
                }
            }
        }
        // 检查行是否已存在相同的数字
        for (int i = 0; i < 9; ++i) {
            if (arr[i][x] == num) {
                return false; // 如果在同一行中找到了相同的数字，则返回false，表示不合法
            }
        }
        // 检查列是否已存在相同的数字
        for (int i = 0; i < 9; ++i) {
            if (arr[y][i] == num) {
                return false; // 如果在同一列中找到了相同的数字，则返回false，表示不合法
            }
        }
        return true; // 如果以上检查都通过，则返回true，表示在该位置填入数字num是合法的
    }

    private boolean flag = false; // 标记是否已经找到第一个解
    private int total = 0; // 用于记录找到的解的数量

    // 使用深度优先搜索生成数独的标准解
    private void DFS(int arr[][], int n, boolean all) {
        if (n < 81) { // 如果还没有填充完所有格子
            if (flag && !all) { // 如果已经找到第一个解且不需要找到所有解，则返回
                return;
            }
            if (arr[n / 9][n % 9] == 0) { // 如果当前位置是空的（需要填充）
                for (int i = 1; i < 10; ++i) { // 尝试填充1到9的数字
                    if (isTrue(arr, n % 9, n / 9, i)) { // 如果填充数字i是合法的
                        arr[n / 9][n % 9] = i; // 填充数字i
                        DFS(arr, n + 1, all); // 递归调用DFS，继续填充下一个格子
                        arr[n / 9][n % 9] = 0; // 回溯，将当前位置重置为0
                    }
                }
            } else {
                DFS(arr, n + 1, all); // 如果当前位置已经填充，则继续填充下一个格子
            }
        } else {
            if (!all) { // 如果不需要找到所有解
                flag = true; // 设置标记，表示已经找到第一个解
                for (int i = 0; i < 9; ++i) {
                    for (int j = 0; j < 9; ++j) {
                        Sudoku[i][j] = arr[i][j]; // 将找到的解复制到Sudoku数组
                        Answer[i][j] = arr[i][j]; // 将解复制到Answer数组
                    }
                }
            } else {
                // 如果需要找到所有解，则将当前解与Answer数组进行比较
                for (int i = 0; i < 9; ++i) {
                    for (int j = 0; j < 9; ++j) {
                        if (arr[i][j] != Answer[i][j]) { // 如果找到不同的解
                            Game[i][j] = Answer[i][j]; // 将Answer数组的解复制到Game数组
                            i = 10; // 跳出循环
                            j = 10; // 跳出循环
                            break;
                        }
                    }
                }
            }
        }
    }

    // 根据难度级别获取需要挖空的格子数量
    private int getDigNumber(int grade) {
        int digNum = 20;
        switch (grade) {
            case 1:
                digNum = 20;
                break;
//            case 2:
//                digNum = 25;
//                break;
//            case 3:
//                digNum = 30;
//                break;
//            case 4:
//                digNum = 35;
//                break;
//            case 5:
//                digNum = 40;
//                break;
//            case 6:
//                digNum = 45;
//                break;
//            case 7:
//                digNum = 50;
//                break;
//            case 8:
//                digNum = 55;
//                break;
//            default:
//                digNum = 20;
//                break;
        }
        return digNum;
    }

 // 挖空一定数量的格子，生成最终的游戏数组
    private void diger(int grade) {
        int t = getDigNumber(grade); // 根据难度等级获取需要挖空的格子数
        Game = new int[9][9]; // 初始化游戏数组，用于存储挖空后的数独数组
        while (t > 0) { // 当需要挖空的格子数大于0时
            int x = new Random().nextInt(9); // 随机生成一个0到8之间的整数作为列索引
            int y = new Random().nextInt(9); // 随机生成一个0到8之间的整数作为行索引
            if (Sudoku[y][x] != 0) { // 如果当前位置的数不是0（即不是已经挖空的格子）
                Sudoku[y][x] = 0; // 将当前位置的数挖空，设置为0
                --t; // 需要挖空的格子数减1
            }
        }
        for (int i = 0; i < 9; ++i) { // 将挖空后的数独数组复制到游戏数组中
            for (int j = 0; j < 9; ++j) {
                Game[i][j] = Sudoku[i][j];
            }
        }
        DFS(Sudoku, 0, true); // 调用DFS方法，尝试找到所有可能的解
    }

    // 将题目或答案保存到文件
    private void saveToFile(String fileName, int[][] data) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    writer.print(data[i][j]);
                    if (j != 8) {
                        writer.print(" ");
                    }
                }
                writer.println
                ();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 获取最终游戏数组
    public int[][] getArr() {
        return this.Game;
    }

    // 获取数独的标准解数组
    public int[][] getAnswer() {
        return this.Answer;
    }
}

