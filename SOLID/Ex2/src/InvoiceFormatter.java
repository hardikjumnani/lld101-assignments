import java.util.*;

public class InvoiceFormatter {
    public static String format(String invId, List<OrderLine> lines, Map<String, MenuItem> menu, BillSummary s) {
        StringBuilder out = new StringBuilder();
        out.append("Invoice# ").append(invId).append("\n");

        for (OrderLine l : lines) {
            MenuItem item = menu.get(l.itemId);
            out.append(String.format("- %s x%d = %.2f\n", item.name, l.qty, item.price * l.qty));
        }

        out.append(String.format("Subtotal: %.2f\n", s.subtotal));
        out.append(String.format("Tax(%.0f%%): %.2f\n", s.taxPct, s.tax));
        out.append(String.format("Discount: -%.2f\n", s.discount));
        out.append(String.format("TOTAL: %.2f\n", s.total));

        return out.toString();
    }
}
