import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class JsonExporter extends Exporter {
    @Override
    public ExportResult export(ExportRequest req) {
        Objects.requireNonNull(req);
        String json = "{\"title\":\"" + escape(req.title) + "\",\"body\":\"" + escape(req.body) + "\"}";
        return new ExportResult("application/json", json.getBytes(StandardCharsets.UTF_8));
    }

    private String escape(String s) {
        if (s == null)
            return "";
        return s.replace("\"", "\\\"");
    }
}
