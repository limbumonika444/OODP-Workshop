
class Competitor13 {
}

class EsportsCompetitor13 extends Competitor13 {

    public void getGamePlayed() {
        System.out.println("I play PUBG");
    }
}

public class Question13Demo {

    public static void main(String[] args) {

        Competitor13 c = new EsportsCompetitor13();

        if (c instanceof EsportsCompetitor13) {

            EsportsCompetitor13 e = (EsportsCompetitor13) c;

            e.getGamePlayed();
        }
    }
}
