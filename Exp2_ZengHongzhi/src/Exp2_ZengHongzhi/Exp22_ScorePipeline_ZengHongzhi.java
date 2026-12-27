package Exp2_ZengHongzhi;

import java.util.Arrays;

//录入分数类
class InputScore {
	private double[] scores;

	public InputScore(double[] scores) {
		this.scores = scores;
	}

	// 获取录入的分数
	public double[] getScores() {
		return scores;
	}
}

//去掉最高分和最低分类
class DelScore {
	private InputScore inputScore;

	public DelScore(InputScore inputScore) {
		this.inputScore = inputScore;
	}

	// 去掉最高分和最低分后的分数
	public double[] getProcessedScores() {
		double[] scores = inputScore.getScores();
		Arrays.sort(scores);
		double[] processedScores = new double[scores.length - 2];
		for (int i = 1; i < scores.length - 1; i++) {
			processedScores[i - 1] = scores[i];
		}
		return processedScores;
	}
}

//计算平均值类
class ComputerAver {
	private DelScore delScore;

	public ComputerAver(DelScore delScore) {
		this.delScore = delScore;
	}

	// 计算平均值
	public double computeAverage() {
		double[] processedScores = delScore.getProcessedScores();
		double sum = 0;
		for (double score : processedScores) {
			sum += score;
		}
		return sum / processedScores.length;
	}
}

//流水线类
class Line {
	private InputScore inputScore;
	private DelScore delScore;
	private ComputerAver computerAver;

	public Line(double[] scores) {
		inputScore = new InputScore(scores);
		delScore = new DelScore(inputScore);
		computerAver = new ComputerAver(delScore);
	}

	// 获取最终评分
	public double getFinalScore() {
		return computerAver.computeAverage();
	}
}

public class Exp22_ScorePipeline_ZengHongzhi {
	public static void main(String[] args) {
        double[] scores = {9.5, 8.7, 9.8, 9.2, 9.9};
        Line line = new Line(scores);
        double finalScore = line.getFinalScore();
        System.out.println("最终评分为：" + finalScore);
    }
}
