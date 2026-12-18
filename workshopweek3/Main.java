package workshopweek3;


public class Main {

    public static void main(String[] args) {

        Name name = new Name("Shrestaa", "");

        AdvancedCompetitor c =
            new AdvancedCompetitor(101, name, "Nepal");

        System.out.println("Competitor ID: "
                           + c.getCompetitorID());

        System.out.println("Name: "
                           + c.getName().getFirstName());

        System.out.println("Level: "
                           + c.getLevel());

        System.out.println("Country: "
                           + c.getCountry());

        System.out.println("Overall Score: "
                           + c.getOverallScore());

        c.extraTraining();
    }
}
