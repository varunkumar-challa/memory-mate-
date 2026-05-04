package memorymate;

import javax.swing.*;
import java.awt.*;

public class HomeFrame extends JFrame {

    public HomeFrame() {
        setTitle("Memory Mate - Personal Diary");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton writeButton = new JButton("Write New Entry");
        JButton viewButton = new JButton("View Entries");

        writeButton.setFocusPainted(false);
        viewButton.setFocusPainted(false);

        writeButton.addActionListener(e -> new WriteEntryFrame());
        viewButton.addActionListener(e -> new ViewEntriesFrame());

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        panel.add(writeButton);
        panel.add(viewButton);

        add(panel);

        setVisible(true);
    }
}
