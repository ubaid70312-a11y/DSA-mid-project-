public class OutageNode {
    String area;
    String startTime;
    String endTime;
    int severity;
    OutageNode next;

    public OutageNode(String area, String startTime, String endTime, int severity) {
        this.area = area;
        this.startTime = startTime;
        this.endTime = endTime;
        this.severity = severity;
        this.next = null;
    }
}
