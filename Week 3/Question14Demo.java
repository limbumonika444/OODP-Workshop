
class Competitor14 {
}

class ArcheryCompetitor14 extends Competitor14 {
}

class EsportsCompetitor14 extends Competitor14 {
}

public class Question14Demo {

    public static void main(String[] args) {

        Competitor14 c = new ArcheryCompetitor14();

        try {

            EsportsCompetitor14 e = (EsportsCompetitor14) c;

            System.out.println("Downcasting successful");

        } catch (ClassCastException e) {

            System.out.println("Invalid downcasting!");
        }
    }
}
