import java.util.Scanner;

public class GradeStatistics {

    public static void main(String[] args) {
        // Windows 控制台默认 GBK，显式按 GBK 解码输入，避免 JDK 18+ 默认 UTF-8 导致中文变 ???
        Scanner scanner = new Scanner(System.in);

        System.out.print("请输入学生人数：");
        int count = scanner.nextInt();

        if (count <= 0) {
            System.out.println("学生人数必须大于 0。");
            scanner.close();
            return;
        }

        // 两个数组下标一一对应：names[i] 对应 scores[i]
        String[] names = new String[count];
        double[] scores = new double[count];

        // 1. 输入学生信息
        for (int i = 0; i < count; i++) {
            System.out.print("请输入第 " + (i + 1) + " 位学生的姓名：");
            names[i] = scanner.next();
            scores[i] = readScore(scanner, names[i]);
        }

        // 2. 输出成绩单
        printScores(names, scores);

        // 3. 输出统计结果
        printSummary(names, scores);

        scanner.close();
    }

    // 读取成绩，并检查是否在 0—100 之间
    public static double readScore(Scanner scanner, String name) {
        while (true) {
            System.out.print(name + " 的成绩（0—100）：");
            double score = scanner.nextDouble();

            if (score >= 0 && score <= 100) {
                return score;
            }

            System.out.println("成绩必须在 0 到 100 之间，请重新输入。");
        }
    }

    // 打印每个学生的姓名、成绩和等级
    public static void printScores(String[] names, double[] scores) {
        System.out.println("\n========== 成绩单 ==========");
        System.out.printf("%-8s %8s %8s%n", "姓名", "成绩", "等级");

        for (int i = 0; i < names.length; i++) {
            System.out.printf(
                "%-8s %8.1f %8s%n",
                names[i],
                scores[i],
                gradeOf(scores[i])
            );
        }
    }

    // 根据成绩返回等级
    public static String gradeOf(double score) {
        if (score >= 90) {
            return "优秀";
        } else if (score >= 80) {
            return "良好";
        } else if (score >= 70) {
            return "中等";
        } else if (score >= 60) {
            return "及格";
        } else {
            return "不及格";
        }
    }

    // 打印统计结果
    public static void printSummary(String[] names, double[] scores) {
        double total = sum(scores);
        double average = total / scores.length;

        int maxIndex = indexOfMax(scores);
        int minIndex = indexOfMin(scores);
        int passCount = countPass(scores);

        System.out.println("\n========== 统计结果 ==========");
        System.out.printf("总分：%.1f%n", total);
        System.out.printf("平均分：%.2f%n", average);
        System.out.printf("最高分：%s %.1f%n", names[maxIndex], scores[maxIndex]);
        System.out.printf("最低分：%s %.1f%n", names[minIndex], scores[minIndex]);
        System.out.printf("及格人数：%d 人%n", passCount);
        System.out.printf("及格率：%.1f%%%n", passCount * 100.0 / scores.length);
    }

    // 求总分
    public static double sum(double[] scores) {
        double total = 0;

        for (double score : scores) {
            total += score;
        }

        return total;
    }

    // 返回最高分所在的下标
    public static int indexOfMax(double[] scores) {
        int maxIndex = 0;

        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > scores[maxIndex]) {
                maxIndex = i;
            }
        }

        return maxIndex;
    }

    // 返回最低分所在的下标
    public static int indexOfMin(double[] scores) {
        int minIndex = 0;

        for (int i = 1; i < scores.length; i++) {
            if (scores[i] < scores[minIndex]) {
                minIndex = i;
            }
        }

        return minIndex;
    }

    // 统计及格人数
    public static int countPass(double[] scores) {
        int count = 0;

        for (double score : scores) {
            if (score >= 60) {
                count++;
            }
        }

        return count;
    }
}
