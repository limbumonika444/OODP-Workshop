
class XXXCompetitor8 {

    public double getOverallScore() {
        return 50;
    }

    public void showDetails() {
        System.out.println("Competitor details");
    }
}

class AdvancedCompetitor8 extends XXXCompetitor8 {

    @Override
    public double getOverallScore() {
        return 90;
    }

    public void extraTraining() {
        System.out.println("Extra training");
    }
}

public class Question8Demo {

    public static void main(String[] args) {

        XXXCompetitor8 c = new AdvancedCompetitor8();

        System.out.println(c.getOverallScore());

        c.showDetails();

        // c.extraTraining();
        // This gives a compilation error.
    }
}
