
class XXXCompetitor6 {

    final int competitorID;

    XXXCompetitor6(int id) {
        competitorID = id;
    }
}

public class Question6Demo {

    public static void main(String[] args) {

        XXXCompetitor6 c = new XXXCompetitor6(101);

        System.out.println("Competitor ID: " + c.competitorID);

        // c.competitorID = 200;
        // This gives a compilation error.
    }
}
