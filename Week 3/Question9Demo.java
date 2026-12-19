
class Competitor9 {

    public double getOverallScore() {
        return 80;
    }
}

class ArcheryCompetitor9 extends Competitor9 {

    public void showArcheryDetails() {
        System.out.println("I play Archery");
    }
}

public class Question9Demo {

    public static void main(String[] args) {

        Competitor9 c = new ArcheryCompetitor9();

        System.out.println(c.getOverallScore());

        // c.showArcheryDetails();
        // This gives a compilation error.
    }
}
