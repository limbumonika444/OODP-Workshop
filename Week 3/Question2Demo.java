
class XXXCompetitor2 {
    private int competitorID;
    private String level;

    public void setCompetitorID(int competitorID) {
        if (competitorID >= 0) {
            this.competitorID = competitorID;
        } else {
            System.out.println("Invalid ID");
        }
    }

    public int getCompetitorID() {
        return competitorID;
    }

    public void setLevel(String level) {
        if (level.equals("Beginner") ||
            level.equals("Intermediate") ||
            level.equals("Advanced")) {

            this.level = level;
        } else {
            System.out.println("Invalid Level");
        }
    }

    public String getLevel() {
        return level;
    }
}

public class Question2Demo {
    public static void main(String[] args) {

        XXXCompetitor c1 = new XXXCompetitor();

        c1.setCompetitorID(101);
        c1.setLevel("Beginner");

        System.out.println(c1.getCompetitorID());
        System.out.println(c1.getLevel());

        c1.setCompetitorID(-5);
        c1.setLevel("Expert");
    }
}
