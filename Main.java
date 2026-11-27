public class Main {
    public static void main(String[] args) {
        ILayout simpleLayout = new SimpleLayout();
        IAppender consoleAppender = new ConsoleAppender(simpleLayout);
        ILogger logger = new Logger(consoleAppender);

        logger.error("3/26/2015 2:08:11 PM", "Error parsing JSON.");
        logger.info("3/26/2015 2:08:11 PM", "User Pesho successfully registered.");

        ILayout xmlLayout = new XmlLayout();
        IAppender xmlAppender = new ConsoleAppender(xmlLayout);
        ILogger xmlLogger = new Logger(xmlAppender);

        xmlLogger.fatal("3/31/2015 5:23:54 PM", "mscorlib.dll does not respond");
        xmlLogger.critical("3/31/2015 5:23:54 PM", "No connection string found in App.config");
    }
}