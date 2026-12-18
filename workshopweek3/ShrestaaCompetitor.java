package workshopweek3;

public class ShrestaaCompetitor {
    private final int competitorID;
    private Name name;
    private String level;
    private String country;

    public ShrestaaCompetitor(int id, Name name,
                         String level, String country) {
        if (id < 0) {
            throw new IllegalArgumentException("Invalid ID");
        }

        this.competitorID = id;
        this.name = name;
        setLevel(level);
        this.country = country;
    }

    public int getCompetitorID() {
        return competitorID;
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
        if (level.equals("Beginner") ||
            level.equals("Intermediate") ||
            level.equals("Advanced")) {
            this.level = level;
        } else {
            throw new IllegalArgumentException("Invalid level");
        }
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

    public double getOverallScore(double[] scores) {
        double total = 0;
        for (double score : scores) {
            total += score;
        }
        return total / scores.length;
    }

    public double getOverallScore(double[] scores,
                                  double[] weights) {
        double total = 0;
        double totalWeight = 0;

        for (int i = 0; i < scores.length; i++) {
            total += scores[i] * weights[i];
            totalWeight += weights[i];
        }

        return total / totalWeight;
    }
}
