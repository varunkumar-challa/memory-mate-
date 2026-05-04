package memorymate;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class ViewEntriesFrame extends JFrame {

    private JList<String> list;
    private DefaultListModel<String> model;
    private JTextArea textArea;

    public ViewEntriesFrame() {
        setTitle("View Diary Entries");
        setSize(650, 400);
        setLocationRelativeTo(null);

        model = new DefaultListModel<>();
        loadEntries();

        list = new JList<>(model);
        JScrollPane listScroll = new JScrollPane(list);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane textScroll = new JScrollPane(textArea);

        JButton deleteButton = new JButton("Delete Entry");

        list.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                String selected = list.getSelectedValue();
                if (selected != null) {
                    textArea.setText(DiaryManager.readEntry(selected));
                }
            }
        });

        deleteButton.addActionListener(e -> {
            String selected = list.getSelectedValue();
            if (selected != null) {
                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Delete selected entry?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    DiaryManager.deleteEntry(selected);
                    model.removeElement(selected);
                    textArea.setText("");
                }
            } else {
                JOptionPane.showMessageDialog(this, "No entry selected!");
            }
        });

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, listScroll, textScroll);
        splitPane.setDividerLocation(220);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(deleteButton);

        add(splitPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void loadEntries() {
        File[] files = DiaryManager.getAllEntries();
        if (files != null) {
            for (File file : files) {
                model.addElement(file.getName());
            }
        }
    }
}
