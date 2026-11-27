public interface IAppender {
    void append(String date, ReportLevel level, String message);
}