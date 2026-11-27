public class Logger implements ILogger {
    private final IAppender appender;

    public Logger(IAppender appender) {
        this.appender = appender;
    }

    @Override
    public void info(String date, String message) {
        log(date, ReportLevel.INFO, message);
    }

    @Override
    public void error(String date, String message) {
        log(date, ReportLevel.ERROR, message);
    }

    @Override
    public void critical(String date, String message) {
        log(date, ReportLevel.CRITICAL, message);
    }

    @Override
    public void fatal(String date, String message) {
        log(date, ReportLevel.FATAL, message);
    }

    private void log(String date, ReportLevel level, String message) {
        appender.append(date, level, message);
    }
}