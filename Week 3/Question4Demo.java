
class XXXCompetitor4 {

    public double getOverallScore() {
        return 0;
    }
}

class BeginnerCompetitor4 extends XXXCompetitor4 {

    @Override
    public double getOverallScore() {
        return 50;
    }
}

class IntermediateCompetitor4 extends XXXCompetitor4 {

    @Override
    public double getOverallScore() {
        return 70;
    }
}

class AdvancedCompetitor4 extends XXXCompetitor4 {

    @Override
    public double getOverallScore() {
        return 90;
    }
}

public class Question4Demo {

    public static void main(String[] args) {

        BeginnerCompetitor4 b = new BeginnerCompetitor4();
        IntermediateCompetitor4 i = new IntermediateCompetitor4();
        AdvancedCompetitor4 a = new AdvancedCompetitor4();

        System.out.println("Beginner: " + b.getOverallScore());
        System.out.println("Intermediate: " + i.getOverallScore());
        System.out.println("Advanced: " + a.getOverallScore());
    }
}
