package SmartCare;



import java.util.List;

class XmlReportGenerator extends ReportGenerator {
	
    public XmlReportGenerator(String admin, IReportStrategy s) { super(admin, s); }

    @Override
    protected String formatHeader() {
        return "<smartCareReport>\n" +
               "  <header>\n" +
               "    <title>Hospital System Matrix Extract Dump</title>\n" +
               "  </header>";
    }

    @Override
    protected String formatBody(List<String> data) {
        StringBuilder sb = new StringBuilder("  <dataset>\n");
        for (String line : data) {
            sb.append("    <recordLine>").append(line.trim()).append("</recordLine>\n");
        }
        sb.append("  </dataset>");
        return sb.toString();
    }

    @Override
    protected String formatFooter() {
        return "  <footer>\n" +
               "    <executionDate>2026-06-09</executionDate>\n" +
               "    <signOffOperator>" + adminName + "</signOffOperator>\n" +
               "  </footer>\n" +
               "</smartCareReport>";
    }
}
  