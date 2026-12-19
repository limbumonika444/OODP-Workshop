
class XXXCompetitor5 {

    public double getOverallScore(double a, double b) {
        return (a + b) / 2;
    }

    public double getOverallScore(double a, double b, String level) {

        double weight;

        if (level.equals("Beginner")) {
            weight = 0.2;
        } else if (level.equals("Intermediate")) {
            weight = 0.3;
        } else {
            weight = 0.5;
        }

        return (a * weight) + (b * (1 - weight));
    }
}

class AdvancedCompetitor5 extends XXXCompetitor5 {

    @Override
    public double getOverallScore(double a, double b) {
        return (a + b) / 2 + 10;
    }
}

public class Question5Demo {

    public static void main(String[] args) {

        XXXCompetitor5 c = new AdvancedCompetitor5();

        System.out.println("Runtime Score: " +
                c.getOverallScore(80, 90));

        System.out.println("Average: " +
                c.getOverallScore(80, 90));

        System.out.println("Weighted Average: " +
                c.getOverallScore(80, 90, "Beginner"));
    }
}
