import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class CsvExporter extends Exporter {
    @Override
    public ExportResult export(ExportRequest req) {
        Objects.requireNonNull(req);
        // Cleaned up but kept lossy for output-match (simulates format constraints)
        String body = req.body == null ? "" : req.body.replace("\n", " ").replace(",", " ");
        String csv = "title,body\n" + req.title + "," + body + "\n";
        return new ExportResult("text/csv", csv.getBytes(StandardCharsets.UTF_8));
    }
}
