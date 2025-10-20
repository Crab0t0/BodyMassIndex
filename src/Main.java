public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();
        double height = 1.87;// рост
        int weight = 98; // вес
        int index = service.calculate(weight, height);
        System.out.println("Индекс массы тела: " + index);
    }
}