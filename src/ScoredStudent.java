public class ScoredStudent extends Student {

    private double percentComplete;

    public ScoredStudent() {
        this.percentComplete = random.nextDouble(0,100.001) ;
    }

    public double getPercentComplete() {
        return percentComplete;
    }

    @Override
    public String toString() {
        return "%s %8.1f%%".formatted(super.toString(), percentComplete);
    }

    @Override
    public boolean matchFieldValue(String fieldName, String value) {
        String fName = fieldName.toUpperCase();
        if (fName.equals("PERCENTCOMPLETE")) {
            double targetPercent = Double.parseDouble(value);
            return this.percentComplete <= targetPercent;
        }
        return super.matchFieldValue(fieldName, value);
    }
}
