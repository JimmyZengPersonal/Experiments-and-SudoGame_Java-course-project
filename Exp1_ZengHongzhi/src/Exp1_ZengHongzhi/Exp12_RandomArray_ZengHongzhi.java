package Exp1_ZengHongzhi;

import java.util.Random;
public class Exp12_RandomArray_ZengHongzhi {
	public static void main(String[] args) {
        // 创建一个5行5列的二维数组
        int[][] array = new int[5][5];
        
        // 使用Random类生成随机整数并赋值给数组
        Random random = new Random();
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = random.nextInt(101); // 生成一个0到100之间的随机整数
            }
        }
        
        // ○1 按行列输出该数组
        System.out.println("二维数组内容：");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
        
        // ○2 求其最外一圈元素之和
        int sumOuterElements = 0;
        for (int i = 0; i < array[0].length; i++) {
            sumOuterElements += array[0][i]; // 第一行
            sumOuterElements += array[array.length - 1][i]; // 最后一行
        }
        for (int i = 1; i < array.length - 1; i++) {
            sumOuterElements += array[i][0]; // 第一列
            sumOuterElements += array[i][array[i].length - 1]; // 最后一列
        }
        System.out.println("最外一圈元素之和: " + sumOuterElements);
        
        // ○3 求主对角线中最大元素的值，指出其位置
        int maxDiagonalElement = array[0][0];
        int maxRow = 0;
        int maxCol = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i][i] > maxDiagonalElement) {
                maxDiagonalElement = array[i][i];
                maxRow = i;
                maxCol = i;
            }
        }
        System.out.println("主对角线中最大元素的值: " + maxDiagonalElement);
        System.out.println("位置: (" + maxRow + ", " + maxCol + ")");
    }
}
