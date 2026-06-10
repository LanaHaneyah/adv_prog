package SmartCare;

import java.util.List;

abstract class ReportGenerator {
    protected String adminName;
    protected IReportStrategy topicStrategy;

    public ReportGenerator(String adminName, IReportStrategy topicStrategy) {
        this.adminName = adminName;
        this.topicStrategy = topicStrategy;
    }

    public final void generateReport(String filePath) {
        StringBuilder builder = new StringBuilder();
        builder.append(formatHeader()).append("\n");
        builder.append(formatBody(topicStrategy.gatherData())).append("\n");
        builder.append(formatFooter()).append("\n");

        FileManager.getInstance().writeToFile(filePath, builder.toString());
    }

    protected abstract String formatHeader();
    protected abstract String formatBody(List<String> data);
    protected abstract String formatFooter();
}
