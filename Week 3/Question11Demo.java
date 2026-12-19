
class Competitor11 {

    public void showDetails() {
        System.out.println("Competitor details");
    }
}

class AdvancedCompetitor11 extends Competitor11 {

    public void extraTraining() {
        System.out.println("Extra training");
    }
}

public class Question11Demo {

    public static void main(String[] args) {

        Competitor11 c = new AdvancedCompetitor11();

        AdvancedCompetitor11 a = (AdvancedCompetitor11) c;

        a.extraTraining();
    }
}
