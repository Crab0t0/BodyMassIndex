public class BmiService {
    public int calculate(int weight, double height) {
        double squareGrowth = (height * height); // рост в квадрат
        int total = (int) (weight / squareGrowth);
        return total;

    }
}
