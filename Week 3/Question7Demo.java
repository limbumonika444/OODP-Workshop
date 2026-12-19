
class CompetitionRules7 {

    final void displayRules() {
        System.out.println("Follow competition rules");
    }
}

class NewRules7 extends CompetitionRules7 {

    // void displayRules() {
    //     System.out.println("New rules");
    // }
}

public class Question7Demo {

    public static void main(String[] args) {

        NewRules7 n = new NewRules7();

        n.displayRules();
    }
}
