package workshopweek3;

public class IntermediateCompetitor extends ShrestaaCompetitor {

    public IntermediateCompetitor(int id, Name name, String country) {
        super(id, name, "Intermediate", country);
    }

    @Override
    public double getOverallScore() {
        return 70.0;
    }
}