public class XmlLayout implements ILayout {
    @Override
    public String format(String date, ReportLevel level, String message) {
        return "<log>" +
                "<date>" + date + "</date>" +
                "<level>" + level + "</level>" +
                "<message>" + message + "</message>" +
                "</log>";
    }
}