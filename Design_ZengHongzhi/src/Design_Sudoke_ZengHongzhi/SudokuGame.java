package Design_Sudoke_ZengHongzhi;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


//  数独游戏界面类
public class SudokuGame extends JFrame {
	private SudokuMaker sudokuMaker; // 数独生成器对象
	private JButton newGameButton;   // 新游戏按钮
	private JButton showAnswerButton; // 显示答案按钮
	private JButton checkAnswerButton; // 检查答案按钮
	private JPanel sudokuPanel; // 数独面板

	// 构造函数
	public SudokuGame() {
	    setTitle("数独游戏"); // 设置窗口标题为"数独游戏"
	    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 设置默认窗口关闭操作为退出程序
	    setLayout(new BorderLayout()); // 设置布局管理器为边界布局

	    sudokuMaker = new SudokuMaker(1); // 创建一个数独生成器对象，并生成一个等级为1的数独游戏

	    newGameButton = new JButton("新游戏"); // 创建新游戏按钮
	    showAnswerButton = new JButton("显示答案"); // 创建显示答案按钮
	    checkAnswerButton = new JButton("检查答案"); // 创建检查答案按钮

	    JPanel buttonPanel = new JPanel(); // 创建一个面板用于放置按钮
	    buttonPanel.add(newGameButton); // 将新游戏按钮添加到按钮面板
	    buttonPanel.add(showAnswerButton); // 将显示答案按钮添加到按钮面板
	    buttonPanel.add(checkAnswerButton); // 将检查答案按钮添加到按钮面板

	    add(buttonPanel, BorderLayout.NORTH); // 将按钮面板添加到主窗口的北边

	    sudokuPanel = new JPanel(); // 创建数独面板
	    sudokuPanel.setLayout(new GridLayout(9, 9)); // 设置数独面板的布局为9行9列的网格布局
	    initializeSudokuPanel(); // 初始化数独面板，填充数独问题
	    add(sudokuPanel, BorderLayout.CENTER); // 将数独面板添加到主窗口的中心

	    // 为新游戏按钮添加事件监听器
	    newGameButton.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            generateNewGame(); // 当按钮被点击时，生成新游戏
	        }
	    });

	    // 为显示答案按钮添加事件监听器
	    showAnswerButton.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            showAnswer(); // 当按钮被点击时，显示答案
	        }
	    });

	    // 为检查答案按钮添加事件监听器
	    checkAnswerButton.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            checkAnswer(); // 当按钮被点击时，检查答案
	        }
	    });

	    pack(); // 根据组件的preferredSize属性调整窗口大小
	    setLocationRelativeTo(null); // 设置窗口居中显示
	    setVisible(true); // 设置窗口可见
	}

 // 初始化数独面板
    private void initializeSudokuPanel() {
        int[][] game = sudokuMaker.getArr(); // 从数独生成器获取数独数组
        for (int i = 0; i < 9; i++) { // 遍历数独的9行
            for (int j = 0; j < 9; j++) { // 遍历数独的9列
                JTextField textField = new JTextField(); // 创建一个网格
                textField.setFont(new Font("Arial", Font.PLAIN, 20)); // 设置文本字段的字体为Arial，普通样式，大小为20
                textField.setHorizontalAlignment(JTextField.CENTER); // 设置文本字段的水平对齐方式为居中
                textField.setEditable(true); // 设置文本字段可编辑
                // 如果数独数组中当前位置的值不为0，即该位置有预设的数字
                if (game[i][j] != 0) {
                    textField.setText(String.valueOf(game[i][j])); // 将预设的数字设置为文本字段的文本
                    textField.setEditable(false); // 设置文本字段为不可编辑，因为预设的数字不能被用户修改
                }
                sudokuPanel.add(textField); // 将文本字段添加到数独面板中
            }
        }
    }

//      生成新游戏
    private void generateNewGame() {
        sudokuMaker = new SudokuMaker(1); // 生成一个新的等级为1的数独游戏
        resetSudokuPanel();
    }

//     显示答案
    private void showAnswer() {
        int[][] answer = sudokuMaker.getAnswer();
        displayAnswer(answer);
    }

//     检查答案
    private void checkAnswer() {
        int[][] answer = sudokuMaker.getAnswer();
        int[][] userSolution = getUserSolution();
        boolean isCorrect = checkSolution(answer, userSolution);
        if (isCorrect) {
            JOptionPane.showMessageDialog(this, "恭喜！你的答案是正确的。", "结果", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "很抱歉，你的答案是错误的。", "结果", JOptionPane.ERROR_MESSAGE);
        }
    }

//      重置数独面板
    private void resetSudokuPanel() {
        sudokuPanel.removeAll();
        initializeSudokuPanel();
        sudokuPanel.revalidate();
        sudokuPanel.repaint();
    }


 // 显示答案到数独面板
 // @param answer 答案数组
 private void displayAnswer(int[][] answer) {
     for (Component component : sudokuPanel.getComponents()) { // 遍历数独面板中的所有组件
         if (component instanceof JTextField) { // 如果组件是JTextField类型
             JTextField textField = (JTextField) component; // 将组件强制转换为JTextField
             int index = sudokuPanel.getComponentZOrder(textField); // 获取文本字段在面板中的索引顺序
             int row = index / 9; // 计算文本字段对应的行索引
             int col = index % 9; // 计算文本字段对应的列索引         
             // 如果文本字段中有用户输入的文本
             if (!textField.getText().trim().equals("")) {
                 int userNum = Integer.parseInt(textField.getText().trim()); // 将用户输入的文本转换为整数
                 // 如果用户输入的数字与答案数组中对应的数字不一致
                 if (userNum != answer[row][col]) {
                     textField.setForeground(Color.RED); // 将文本字段的前景颜色设置为红色，表示错误
                 }
                 continue; // 继续处理下一个组件
             }
             // 如果文本字段为空，则将答案数组中对应的数字设置为文本字段的文本
             textField.setText(String.valueOf(answer[row][col]));
         }
     }
 }

//      获取用户填入的数独解
//      @return 用户填入的数独解数组
    private int[][] getUserSolution() {
        int[][] userSolution = new int[9][9];
        int index = 0;
        for (Component component : sudokuPanel.getComponents()) {
            if (component instanceof JTextField) {
                JTextField textField = (JTextField) component;
                int num = textField.getText().trim().equals("") ? 0 : Integer.parseInt(textField.getText().trim());
                userSolution[index / 9][index % 9] = num;
                index++;
            }
        }
        return userSolution;
    }

//      检查数独解是否正确
//      @param answer 标准答案数组
//      @param userSolution 用户填入的解数组
//      @return 解是否正确
    private boolean checkSolution(int[][] answer, int[][] userSolution) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (answer[i][j] != userSolution[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

//     主函数，启动数独游戏界面
//     @param args 参数
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SudokuGame();
            }
        });
    }
}
