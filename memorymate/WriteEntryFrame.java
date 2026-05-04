package memorymate;

import javax.swing.*;
import java.awt.*;

public class WriteEntryFrame extends JFrame {

    private JTextArea textArea;

    public WriteEntryFrame() {
        setTitle("Write Diary Entry");
        setSize(500, 400);
        setLocationRelativeTo(null);

        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);

        JButton saveButton = new JButton("Save Entry");

        saveButton.addActionListener(e -> {
            String content = textArea.getText().trim();
            if (!content.isEmpty()) {
                DiaryManager.saveEntry(content);
                JOptionPane.showMessageDialog(this, "Entry Saved!");
                textArea.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Entry is empty!");
            }
        });

        add(scrollPane, BorderLayout.CENTER);
        add(saveButton, BorderLayout.SOUTH);

        setVisible(true);
    }
}
