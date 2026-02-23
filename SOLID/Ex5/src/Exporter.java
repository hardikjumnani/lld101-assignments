public abstract class Exporter {
    /**
     * Exports the given request to a specific format.
     * 
     * @param req The request to export. Must not be null.
     * @return The result of the export.
     * @throws IllegalArgumentException if the content exceeds format-specific
     *                                  physical limits.
     * @throws NullPointerException     if req is null.
     */
    public abstract ExportResult export(ExportRequest req);
}
