import java.awt.*;
import java.io.*;     
import javax.swing.*;

public class Notepad extends JFrame {
    JTextArea textArea;
    JFileChooser fileChooser = new JFileChooser();
    File currentFile = null;

    public Notepad() {
        setTitle("Untitled - Notepad");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Text area
        textArea = new JTextArea();
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        // Menu bar
        JMenuBar menuBar = new JMenuBar();

        // ---------------- File Menu ----------------
        JMenu fileMenu = new JMenu("File");

        JMenuItem newItem = new JMenuItem("New");
        newItem.addActionListener(e -> {
            textArea.setText("");
            currentFile = null;
            setTitle("Untitled - Notepad");
        });

        JMenuItem openItem = new JMenuItem("Open");
        openItem.addActionListener(e -> openFile());

        JMenuItem saveItem = new JMenuItem("Save");
        saveItem.addActionListener(e -> saveFile());

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        // ---------------- Edit Menu ----------------
        JMenu editMenu = new JMenu("Edit");

        JMenuItem cutItem = new JMenuItem("Cut");
        cutItem.addActionListener(e -> textArea.cut());

        JMenuItem copyItem = new JMenuItem("Copy");
        copyItem.addActionListener(e -> textArea.copy());

        JMenuItem pasteItem = new JMenuItem("Paste");
        pasteItem.addActionListener(e -> textArea.paste());

        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);

        // ---------------- Format Menu ----------------
        JMenu formatMenu = new JMenu("Format");

        // Change text color
        JMenuItem colorItem = new JMenuItem("Font Color");
        colorItem.addActionListener(e -> {
            Color newColor = JColorChooser.showDialog(this, "Choose Text Color", textArea.getForeground());
            if (newColor != null) {
                textArea.setForeground(newColor);
            }
        });

        // Change font size
        JMenuItem fontItem = new JMenuItem("Font");
        fontItem.addActionListener(e -> {
            String sizeStr = JOptionPane.showInputDialog(this, "Enter font size:", "16");
            if (sizeStr != null) {
                try {
                    int newSize = Integer.parseInt(sizeStr);
                    textArea.setFont(new Font("Serif", Font.PLAIN, newSize));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid number!");
                }
            }
        });

        formatMenu.add(colorItem);
        formatMenu.add(fontItem);

        // ---------------- Help Menu ----------------
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Notepad Project\nName: PTC Sandamini\nIndex No: s15560")
        );
        helpMenu.add(aboutItem);

        // Add menus to menu bar
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(formatMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    // ---------------- Open File ----------------
    void openFile() {
        int option = fileChooser.showOpenDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            currentFile = fileChooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(currentFile))) {
                textArea.read(reader, null);
                setTitle(currentFile.getName() + " - Notepad");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error opening file!");
            }
        }
    }

    // ---------------- Save File ----------------
    void saveFile() {
        try {
            if (currentFile == null) {
                int option = fileChooser.showSaveDialog(this);
                if (option == JFileChooser.APPROVE_OPTION) {
                    currentFile = fileChooser.getSelectedFile();
                } else {
                    return; // Cancel
                }
            }
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(currentFile))) {
                textArea.write(writer);
                setTitle(currentFile.getName() + " - Notepad");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error saving file!");
        }
    }

    public static void main(String[] args) {
        Notepad notepad = new Notepad();
        notepad.setVisible(true);
    }
}
