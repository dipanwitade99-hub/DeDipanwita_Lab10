package sortedList;

import javax.swing.*;
import java.awt.*;

public class SortedListGUI extends JFrame {

    private final SortedList sortedList = new SortedList();
    private final JTextArea outputArea = new JTextArea(15, 40);
    private final JTextField inputField = new JTextField(15);
    private final JTextField searchField = new JTextField(15);

    public SortedListGUI() {
        super("SortedList GUI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        outputArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(outputArea);

        JPanel addPanel = new JPanel();
        addPanel.add(new JLabel("Add item:"));
        addPanel.add(inputField);
        JButton addButton = new JButton("Add");
        addPanel.add(addButton);

        JPanel searchPanel = new JPanel();
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        JButton searchButton = new JButton("Search");
        searchPanel.add(searchButton);

        setLayout(new BorderLayout());
        add(addPanel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(searchPanel, BorderLayout.SOUTH);


        addButton.addActionListener(e -> {
            String text = inputField.getText().trim();
            if (!text.isEmpty()) {
                sortedList.add(text);
                updateOutput("Added: " + text);
                inputField.setText("");
            }
        });


        searchButton.addActionListener(e -> {
            String key = searchField.getText().trim();
            if (!key.isEmpty()) {
                int index = sortedList.findInsertPosition(key);
                boolean found = sortedList.contains(key);

                if (found) {
                    updateOutput("Search for \"" + key + "\": FOUND at index " + index);
                } else {
                    updateOutput("Search for \"" + key + "\": NOT FOUND.\n"
                            + "Would be inserted at index: " + index);
                }
                searchField.setText("");
            }
        });

        pack();
        setVisible(true);
    }

    private void updateOutput(String message) {
        outputArea.append(message + "\n");
        outputArea.append("List: " + sortedList + "\n\n");
    }

    public static void main(String[] args) {
        new SortedListGUI();
    }
}
