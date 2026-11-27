public interface ILogger {
    void info(String date, String message);
    void error(String date, String message);
    void critical(String date, String message);
    void fatal(String date, String message);
}