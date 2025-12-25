package tools;

public class Tool {
    //判断角色是否重合
    public static double calculateOverlapRate(int x1, int y1, int width1, int height1, int x2, int y2, int width2, int height2) {
        // 计算重叠区域的边界
        int overlapLeft = Math.max(x1, x2);
        int overlapRight = Math.min(x1 + width1, x2 + width2);
        int overlapTop = Math.max(y1, y2);
        int overlapBottom = Math.min(y1 + height1, y2 + height2);

        // 检查是否存在重叠
        if (overlapLeft >= overlapRight || overlapTop >= overlapBottom) {
            return 0.0; // 无重叠，返回0%
        }

        // 计算重叠区域面积
        double overlapArea = (overlapRight - overlapLeft) * (overlapBottom - overlapTop);

        // 计算两个矩形的总面积
        double totalArea = width1 * height1 + width2 * height2 - overlapArea;

        // 计算重合率（重叠面积占总面积的比例）
        return (overlapArea / totalArea) * 100.0;
    }
}
