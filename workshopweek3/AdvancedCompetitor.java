package workshopweek3;


public class AdvancedCompetitor extends ShrestaaCompetitor {

    public AdvancedCompetitor(int id, Name name, String country) {
        super(id, name, "Advanced", country);
    }

    @Override
    public double getOverallScore() {
        return 90.0;
    }

    public void extraTraining() {
        System.out.println("Extra training for Shrestaa.");
    }
}
