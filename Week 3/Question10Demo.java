
import java.util.ArrayList;

class Competitor10 {

    public void getFullDetails() {
        System.out.println("General Competitor");
    }
}

class ArcheryCompetitor10 extends Competitor10 {

    @Override
    public void getFullDetails() {
        System.out.println("Archery Competitor");
    }
}

class EsportsCompetitor10 extends Competitor10 {

    @Override
    public void getFullDetails() {
        System.out.println("Esports Competitor");
    }
}

class ShootingCompetitor10 extends Competitor10 {

    @Override
    public void getFullDetails() {
        System.out.println("Shooting Competitor");
    }
}

public class Question10Demo {

    public static void main(String[] args) {

        ArrayList<Competitor10> list = new ArrayList<>();

        Competitor10 c1 = new ArcheryCompetitor10();
        Competitor10 c2 = new EsportsCompetitor10();
        Competitor10 c3 = new ShootingCompetitor10();

        list.add(c1);
        list.add(c2);
        list.add(c3);

        for (Competitor10 c : list) {

            c.getFullDetails();
        }
    }
}
