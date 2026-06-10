package SmartCare;

import java.util.List;

class TextReportGenerator extends ReportGenerator {
    public TextReportGenerator(String admin, IReportStrategy s) { 
        super(admin, s); 
    }

    @Override
    protected String formatHeader() {
        return "SMART CARE REGIONAL CORE TEXT DOCUMENT AUDIT\n" +
               "Summary: Active System Entity Metrics Log\n";
    }

    @Override
    protected String formatBody(List<String> data) { 
        return String.join("\n", data); 
    }

    @Override
    protected String formatFooter() {
        return "Timestamp Archive: 2026-06-09 | Authorized Root Sign-Off: " + adminName + "\n";
    }
}
