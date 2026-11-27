public class ConsoleAppender implements IAppender {
    private ILayout layout;
    public ConsoleAppender(ILayout layout) {
        this.layout = layout;
    }
    @Override
    public void append(String date, ReportLevel level, String message) {
        System.out.println(layout.format(date, level, message));
    }
}