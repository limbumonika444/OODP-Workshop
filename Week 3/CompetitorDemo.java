
class Name {
    private String firstName;
    private String lastName;

    Name(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}

class XXXCompetitor {

    private int competitorID;
    private Name name;
    private String level;
    private String country;

    public int getCompetitorID() {
        return competitorID;
    }

    public void setCompetitorID(int competitorID) {
        this.competitorID = competitorID;
    }

    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getOverallScore() {
        return 0.0;
    }
}

public class CompetitorDemo {

    public static void main(String[] args) {

        Name n1 = new Name("Monikaa", "Limbu");

        XXXCompetitor c1 = new XXXCompetitor();

        c1.setCompetitorID(101);
        c1.setName(n1);
        c1.setLevel("Beginner");
        c1.setCountry("Nepal");

        System.out.println("Competitor ID: " + c1.getCompetitorID());
        System.out.println("Name: " + c1.getName().getFirstName()
                + " " + c1.getName().getLastName());
        System.out.println("Level: " + c1.getLevel());
        System.out.println("Country: " + c1.getCountry());
        System.out.println("Overall Score: " + c1.getOverallScore());
    }
}
