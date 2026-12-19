
import java.util.ArrayList;

class Competitor12 {
}

class ArcheryCompetitor12 extends Competitor12 {

    public void archeryMethod() {
        System.out.println("Archery practice");
    }
}

class EsportsCompetitor12 extends Competitor12 {

    public void esportsMethod() {
        System.out.println("Playing games");
    }
}

class ShootingCompetitor12 extends Competitor12 {

    public void shootingMethod() {
        System.out.println("Shooting practice");
    }
}

public class Question12Demo {

    public static void main(String[] args) {

        ArrayList<Competitor12> list = new ArrayList<>();

        list.add(new ArcheryCompetitor12());
        list.add(new EsportsCompetitor12());
        list.add(new ShootingCompetitor12());

        for (Competitor12 c : list) {

            if (c instanceof ArcheryCompetitor12) {

                ArcheryCompetitor12 a = (ArcheryCompetitor12) c;
                a.archeryMethod();

            } else if (c instanceof EsportsCompetitor12) {

                EsportsCompetitor12 e = (EsportsCompetitor12) c;
                e.esportsMethod();

            } else if (c instanceof ShootingCompetitor12) {

                ShootingCompetitor12 s = (ShootingCompetitor12) c;
                s.shootingMethod();
            }
        }
    }
}
