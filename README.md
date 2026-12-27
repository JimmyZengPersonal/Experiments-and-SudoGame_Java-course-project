# Java 课程实验与大作业

Java 程序设计课程的三次实验（Exp1–Exp3）与课程大作业（数独游戏），包含 4 个独立的 Eclipse 工程以及实验报告。

## 内容一览

### Exp1_ZengHongzhi — 基础语法实验

| 类 | 功能 |
| --- | --- |
| `Exp11_Helloworld_ZengHongzhi` | 输出学号、班级、姓名和 Hello World |
| `Exp12_RandomArray_ZengHongzhi` | 随机生成 5×5 二维数组（0–100），输出数组、最外圈元素之和、主对角线最大元素及其位置 |
| `Exp13_AverageWaitTime_ZengHongzhi` | 模拟 100000 次旅客候车，估算平均等待时间（发车间隔 40 分钟，每次随机堵车 0–30 分钟） |
| `Exp14_GuessNumber_ZengHongzhi` | 猜数字小游戏：每局 3 次机会，按猜中次数计分，失败扣 2 分 |

### Exp2_ZengHongzhi — 面向对象实验

| 类 | 功能 |
| --- | --- |
| `Exp21_Payrollsystem_ZengHongzhi` | 员工工资体系：抽象类 `Employee` + 固定月薪 / 计时 / 提成 / 底薪加提成 4 种子类，生日月份加 100 元红包 |
| `Exp22_ScorePipeline_ZengHongzhi` | 评分流水线：录入分数 → 去掉一个最高分和一个最低分 → 计算平均分 |
| `Exp23_Simulate_boar_ZengHongzhi` | 用 `PCI` 接口模拟主板：显卡 / 声卡 / 网卡，开机按插槽顺序启动，关机逆序停止 |
| `Exp24_ConsumerTreasure_ZengHongzhi` | 消费宝支付：关联 / 解绑银行卡，支付时依次从各卡扣款（控制台交互） |

### Exp3_ZengHongzhi — 文件 IO 实验

| 文件 | 说明 |
| --- | --- |
| `Exp31_StudentDataStorage_ZengHongzhi` | `Student` 类 + 学生信息写入 `students.txt`，再读回并打印 |
| `students.txt` | 示例数据，每行格式为 `姓名,班级,学号` |

### Design_ZengHongzhi — 大作业：数独游戏

| 类 | 功能 |
| --- | --- |
| `SudokuMaker` | 随机填入若干数字后用 DFS 生成完整解，再挖空生成题目，并检查解的唯一性；结果保存到 `sudoku_puzzle.txt` / `sudoku_answer.txt` |
| `SudokuGame` | Swing 图形界面：9×9 网格，支持「新游戏」「显示答案」「检查答案」 |

`sudoku_puzzle.txt` 为题目（`0` 表示空格），`sudoku_answer.txt` 为对应答案。

### 报告

`Java课程实验及大作业报告.doc` — 全部实验与大作业的实验报告。

## 目录结构

```
.
├── Exp1_ZengHongzhi/               # 实验1 Eclipse 工程
│   ├── src/Exp1_ZengHongzhi/*.java
│   ├── bin/                        # 编译输出（.class）
│   ├── .classpath / .project / .settings/
├── Exp2_ZengHongzhi/               # 实验2 Eclipse 工程（结构同上）
├── Exp3_ZengHongzhi/               # 实验3 Eclipse 工程（结构同上，含 students.txt）
├── Design_ZengHongzhi/             # 大作业 Eclipse 工程（含 sudoku_puzzle.txt / sudoku_answer.txt）
├── Java课程实验及大作业报告.doc
└── README.md
```

## 运行方式

环境要求：JDK 17 及以上。4 个工程均为 Eclipse 工程（JavaSE-17，UTF-8 编码），源码含 `module-info.java`。

**方式一：Eclipse 导入**

`File → Import → General → Existing Projects into Workspace`，选择本项目根目录（会一次列出 4 个工程），导入后右键要运行的类 → `Run As → Java Application`。

**方式二：命令行（在对应工程目录下）**

```bash
cd Exp1_ZengHongzhi
javac -encoding UTF-8 -d bin src/module-info.java src/Exp1_ZengHongzhi/*.java
java --module-path bin -m Exp1_ZengHongzhi/Exp1_ZengHongzhi.Exp12_RandomArray_ZengHongzhi
```

其他类按同样方式运行，模块名与主类对应关系如下：

| 工程（模块名） | 主类 |
| --- | --- |
| `Exp1_ZengHongzhi` | `Exp1_ZengHongzhi.Exp11_Helloworld_ZengHongzhi`<br>`Exp1_ZengHongzhi.Exp12_RandomArray_ZengHongzhi`<br>`Exp1_ZengHongzhi.Exp13_AverageWaitTime_ZengHongzhi`<br>`Exp1_ZengHongzhi.Exp14_GuessNumber_ZengHongzhi` |
| `Exp2_ZengHongzhi` | `Exp2_ZengHongzhi.Exp21_Payrollsystem_ZengHongzhi`<br>`Exp2_ZengHongzhi.Exp22_ScorePipeline_ZengHongzhi`<br>`Exp2_ZengHongzhi.Exp23_Simulate_boar_ZengHongzhi`<br>`Exp2_ZengHongzhi.Exp24_ConsumerTreasure_ZengHongzhi` |
| `Exp3_ZengHongzhi` | `Exp3_ZengHongzhi.Exp31_StudentDataStorage_ZengHongzhi` |
| `Design_ZengHongzhi` | `Design_Sudoke_ZengHongzhi.SudokuGame`（Swing 界面）<br>`Design_Sudoke_ZengHongzhi.SudokuMaker` |

> 说明：
> - `Exp14`、`Exp24` 为控制台交互程序，运行后按提示输入（`Exp24` 请输入消费宝密码 `123456` 和金额，如 `500`）。
> - `students.txt`、`sudoku_puzzle.txt`、`sudoku_answer.txt` 是程序运行时的数据文件，读取 / 生成路径相对于当前工作目录。
