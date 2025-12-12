import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;


public class MainGUI extends JFrame {
    private OutageList outageList = new OutageList();
    private AreaTracker areaTracker = new AreaTracker();
    private UndoStack undoStack = new UndoStack();

    private DefaultTableModel tableModel;
    private JTable table;

    private JTextField areaField, startField, endField, severityField;

    public MainGUI() {
        setTitle("Karachi Power Outage Logging System");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- Input Panel ---
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(new Color(25, 25, 100));
        inputPanel.setLayout(new GridLayout(5,2,10,10));

        areaField = new JTextField();
        startField = new JTextField();
        endField = new JTextField();
        severityField = new JTextField();

        inputPanel.add(new JLabel("Area:")); inputPanel.add(areaField);
        inputPanel.add(new JLabel("Start Time:")); inputPanel.add(startField);
        inputPanel.add(new JLabel("End Time:")); inputPanel.add(endField);
        inputPanel.add(new JLabel("Severity (1-5):")); inputPanel.add(severityField);

        JButton addButton = new JButton("Add Report");
        JButton undoButton = new JButton("Undo Last");
        JButton sortButton = new JButton("Sort by Outages");
        inputPanel.add(addButton); inputPanel.add(undoButton);

        add(inputPanel, BorderLayout.NORTH);

        // --- Table Panel ---
        String[] columns = {"Area", "Start Time", "End Time", "Severity", "Total Outages"};
        tableModel = new DefaultTableModel(columns,0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(new Color(230, 230, 250));

        add(scrollPane, BorderLayout.CENTER);

        // --- Button Actions ---
        addButton.addActionListener(e -> addReport());
        undoButton.addActionListener(e -> undoReport());
        sortButton.addActionListener(e -> sortTable());

        // --- Bottom Panel ---
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(72, 61, 139));
        JButton refreshButton = new JButton("Refresh Table");
        bottomPanel.add(refreshButton);
        bottomPanel.add(sortButton);
        add(bottomPanel, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> refreshTable());

        setVisible(true);
    }

    private void addReport() {
        String area = areaField.getText().trim();
        String start = startField.getText().trim();
        String end = endField.getText().trim();
        int severity;

        if(area.isEmpty() || start.isEmpty() || end.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        try { severity = Integer.parseInt(severityField.getText().trim()); }
        catch(Exception ex) { JOptionPane.showMessageDialog(this, "Severity must be 1-5"); return; }

        if(severity < 1 || severity > 5) { JOptionPane.showMessageDialog(this,"Severity must be 1-5"); return; }

        OutageNode node = new OutageNode(area, start, end, severity);
        outageList.addReport(node);
        undoStack.push(node);
        areaTracker.logArea(area);

        refreshTable();

        areaField.setText(""); startField.setText(""); endField.setText(""); severityField.setText("");
    }

    private void undoReport() {
        OutageNode node = undoStack.pop();
        if(node != null) {
            outageList.removeReport(node);
            areaTracker.removeArea(node.area);
            refreshTable();
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        OutageNode current = outageList.head;
        while(current != null){
            int total = areaTracker.getCount(current.area);
            tableModel.addRow(new Object[]{current.area, current.startTime, current.endTime, current.severity, total});
            current = current.next;
        }
    }

    private void sortTable() {
        List<Map.Entry<String,Integer>> areaList = new ArrayList<>(areaTracker.getAllAreas().entrySet());
        areaList.sort((a,b) -> b.getValue() - a.getValue()); // descending

      tableModel.setRowCount(0);
        for(Map.Entry<String,Integer> entry : areaList) {
            OutageNode current = outageList.head;
            while(current != null){
                if(current.area.equals(entry.getKey())){
                    tableModel.addRow(new Object[]{current.area, current.startTime, current.endTime, current.severity, entry.getValue()});
                    break;
                }
                current = current.next;
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainGUI::new);
    }
}
