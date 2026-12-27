package Exp1_ZengHongzhi;

import java.util.Random;

public class Exp13_AverageWaitTime_ZengHongzhi {
	public static void main(String[] args) {
        // 模拟次数
        int simulations = 100000;
        // 总等待时间
        int totalWaitTime = 0;

        // 进行多次模拟
        for (int i = 0; i < simulations; i++) {
            // 模拟旅客到达的随机时间
            int arrivalTime = 60 + (int) (Math.random() * 31);
            // 计算等待时间
            int waitTime = calculateWaitTime(arrivalTime);
            // 累加等待时间
            totalWaitTime += waitTime;
        }

        // 计算平均等待时间
        double averageWaitTime = (double) totalWaitTime / simulations;
        System.out.println("平均等待时间：" + averageWaitTime + "分钟");
    }

    // 计算等待时间的方法
    public static int calculateWaitTime(int arrivalTime) {
        // 计算实际发车时间
        int departureTime = 60;
        while (departureTime < arrivalTime) {
            // 考虑堵车可能导致的延迟
            departureTime += 40 + new Random().nextInt(31);
        }
        // 计算等待时间
        int waitTime = departureTime - arrivalTime;
        return waitTime;
    }
}
