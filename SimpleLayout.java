public class SimpleLayout implements ILayout {
    @Override
    public String format(String date, ReportLevel level, String message) {
        return date + " - " + level + " - " + message;
    }
}