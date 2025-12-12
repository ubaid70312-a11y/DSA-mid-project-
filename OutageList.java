public class OutageList {
    OutageNode head;

    public void addReport(OutageNode node) {
        node.next = head;
        head = node;
    }

    public void removeReport(OutageNode node) {
        if(head == null) return;
        if(head == node) {
            head = head.next;
            return;
        }
        OutageNode current = head;
        while(current.next != null && current.next != node) {
            current = current.next;
        }
        if(current.next == node) current.next = node.next;
    }

    public void displayReports() {
        OutageNode current = head;
        while(current != null){
            System.out.println(current.area + " | " + current.startTime + " - " + current.endTime + " | Severity: " + current.severity);
            current = current.next;
        }
    }
}
