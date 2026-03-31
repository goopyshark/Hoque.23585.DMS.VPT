package com.vpt;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.List;

/**
 * VPTGui is the graphical user interface (GUI) for the Valorant Performance Tracker.
 *
 * This class is responsible for:
 * - Displaying the window and layout
 * - Accepting user input through text fields
 * - Handling button interactions
 * - Calling MatchManager methods for CRUD operations
 *
 * This class does NOT store data itself.
 * It communicates with MatchManager, which handles all logic and storage.
 */
public class VPTGui extends JFrame {

    // MatchManager handles all backend logic and data operations
    private final MatchManager manager;

    // Output area to display messages and records
    private JTextArea displayArea;

    // Input fields for match data
    private JTextField idField;
    private JTextField agentField;
    private JTextField mapField;
    private JTextField killsField;
    private JTextField deathsField;
    private JTextField assistsField;
    private JTextField hsField;
    private JTextField winField;
    private JTextField dateField;
    private JTextField notesField;

    /**
     * Constructor sets up the entire GUI.
     */
    public VPTGui() {
        manager = new MatchManager();

        setTitle("Valorant Performance Tracker");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(245, 247, 250));

        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        mainPanel.add(createFormPanel(), BorderLayout.WEST);
        mainPanel.add(createDisplayPanel(), BorderLayout.CENTER);
        mainPanel.add(createButtonPanel(), BorderLayout.SOUTH);

        setContentPane(mainPanel);
        setVisible(true);
    }

    /**
     * Creates the top header panel.
     */
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(34, 40, 49));
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel titleLabel = new JLabel("Valorant Performance Tracker");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 26));

        JLabel subtitleLabel = new JLabel("GUI Phase - CRUD, Validation, and Analytics");
        subtitleLabel.setForeground(new Color(210, 215, 223));
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setOpaque(false);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);

        headerPanel.add(textPanel, BorderLayout.CENTER);

        return headerPanel;
    }

    /**
     * Creates the left-side form panel for data input.
     */
    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setPreferredSize(new Dimension(350, 0));
        formPanel.setBackground(Color.WHITE);

        TitledBorder border = BorderFactory.createTitledBorder("Match Input");
        border.setTitleFont(new Font("SansSerif", Font.BOLD, 16));
        formPanel.setBorder(border);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Create and style all input fields
        idField = new JTextField();
        styleTextField(idField);

        agentField = new JTextField();
        styleTextField(agentField);

        mapField = new JTextField();
        styleTextField(mapField);

        killsField = new JTextField();
        styleTextField(killsField);

        deathsField = new JTextField();
        styleTextField(deathsField);

        assistsField = new JTextField();
        styleTextField(assistsField);

        hsField = new JTextField();
        styleTextField(hsField);

        winField = new JTextField();
        styleTextField(winField);

        dateField = new JTextField();
        styleTextField(dateField);

        notesField = new JTextField();
        styleTextField(notesField);

        addFormRow(formPanel, gbc, 0, "Match ID:", idField);
        addFormRow(formPanel, gbc, 1, "Agent Name:", agentField);
        addFormRow(formPanel, gbc, 2, "Map Name:", mapField);
        addFormRow(formPanel, gbc, 3, "Kills:", killsField);
        addFormRow(formPanel, gbc, 4, "Deaths:", deathsField);
        addFormRow(formPanel, gbc, 5, "Assists:", assistsField);
        addFormRow(formPanel, gbc, 6, "Headshot %:", hsField);
        addFormRow(formPanel, gbc, 7, "Win (true/false):", winField);
        addFormRow(formPanel, gbc, 8, "Match Date:", dateField);
        addFormRow(formPanel, gbc, 9, "Notes:", notesField);

        return formPanel;
    }

    /**
     * Helper method to add one label + text field row to the form.
     */
    private void addFormRow(JPanel panel, GridBagConstraints gbc, int row, String labelText, JTextField field) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("SansSerif", Font.PLAIN, 13));

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.3;
        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        panel.add(field, gbc);
    }

    /**
     * Applies consistent styling to all text fields.
     * Fixes macOS issue where text may be invisible.
     */
    private void styleTextField(JTextField field) {
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));

        // Force visible text and caret colors
        field.setBackground(Color.WHITE);
        field.setForeground(Color.BLACK);
        field.setCaretColor(Color.BLACK);

        // Ensure proper rendering
        field.setOpaque(true);

        // Optional clean border styling
        field.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
    }

    /**
     * Creates the center output panel.
     */
    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        displayArea.setLineWrap(true);
        displayArea.setWrapStyleWord(true);
        displayArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(displayArea);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Creates the bottom button panel.
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 4, 10, 10));
        panel.setBackground(new Color(245, 247, 250));

        JButton loadBtn = createStyledButton("Load File", new Color(52, 152, 219));
        JButton addBtn = createStyledButton("Add Match", new Color(46, 204, 113));
        JButton viewBtn = createStyledButton("View All", new Color(155, 89, 182));
        JButton updateBtn = createStyledButton("Update Match", new Color(241, 196, 15));
        JButton deleteBtn = createStyledButton("Delete Match", new Color(231, 76, 60));
        JButton summaryBtn = createStyledButton("Generate Summary", new Color(52, 73, 94));
        JButton clearBtn = createStyledButton("Clear Fields", new Color(127, 140, 141));
        JButton kdaBtn = createStyledButton("Calculate KDA", new Color(230, 126, 34));

        loadBtn.addActionListener(e -> loadFile());
        addBtn.addActionListener(e -> addMatch());
        viewBtn.addActionListener(e -> displayMatches());
        updateBtn.addActionListener(e -> updateMatch());
        deleteBtn.addActionListener(e -> deleteMatch());
        summaryBtn.addActionListener(e -> generateSummary());
        clearBtn.addActionListener(e -> clearFields());
        kdaBtn.addActionListener(e -> calculateKDA());

        panel.add(loadBtn);
        panel.add(addBtn);
        panel.add(viewBtn);
        panel.add(updateBtn);
        panel.add(deleteBtn);
        panel.add(summaryBtn);
        panel.add(clearBtn);
        panel.add(kdaBtn);

        return panel;
    }

    /**
     * Creates styled buttons with visible text and macOS-safe rendering.
     */
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);

        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setBackground(color);
        button.setForeground(Color.WHITE);

        // Fix for macOS rendering issues
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);

        button.setPreferredSize(new Dimension(140, 42));

        return button;
    }

    /**
     * Opens a file chooser so the user can select the input text file.
     */
    private void loadFile() {
        JFileChooser chooser = new JFileChooser();

        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            String path = chooser.getSelectedFile().getAbsolutePath();
            String result = manager.loadFromFile(path);
            displayArea.setText("Selected file:\n" + path + "\n\n" + result);
        } else {
            displayArea.setText("File loading cancelled.\n");
        }
    }

    /**
     * Adds a new match after validating the entered input.
     */
    private void addMatch() {
        try {
            int id = Integer.parseInt(idField.getText().trim());

            if (manager.exists(id)) {
                displayArea.setText("Error: A match with that ID already exists.\n");
                return;
            }

            String agent = agentField.getText().trim();
            String map = mapField.getText().trim();
            int kills = Integer.parseInt(killsField.getText().trim());
            int deaths = Integer.parseInt(deathsField.getText().trim());
            int assists = Integer.parseInt(assistsField.getText().trim());
            double hs = Double.parseDouble(hsField.getText().trim());
            String winText = winField.getText().trim();
            String date = dateField.getText().trim();
            String notes = notesField.getText().trim();

            if (agent.isEmpty() || map.isEmpty() || date.isEmpty()) {
                displayArea.setText("Agent name, map name, and match date cannot be empty.\n");
                return;
            }

            if (kills < 0 || deaths < 0 || assists < 0) {
                displayArea.setText("Kills, deaths, and assists cannot be negative.\n");
                return;
            }

            if (hs < 0 || hs > 100) {
                displayArea.setText("Headshot percentage must be between 0 and 100.\n");
                return;
            }

            if (!winText.equalsIgnoreCase("true") && !winText.equalsIgnoreCase("false")) {
                displayArea.setText("Win must be entered as true or false.\n");
                return;
            }

            boolean win = Boolean.parseBoolean(winText);

            MatchRecord match = new MatchRecord(
                    id, agent, map, kills, deaths, assists, hs, win, date, notes
            );

            String result = manager.addMatch(match);
            displayArea.setText(result);

        } catch (NumberFormatException e) {
            displayArea.setText("Invalid input. Match ID, kills, deaths, assists, and headshot % must be numeric.\n");
        }
    }

    /**
     * Displays all loaded matches in the output area.
     */
    private void displayMatches() {
        List<MatchRecord> matches = manager.getAllMatches();

        if (matches.isEmpty()) {
            displayArea.setText("No match records available.\n");
            return;
        }

        displayArea.setText("");
        for (MatchRecord match : matches) {
            displayArea.append(match.toString() + "\n\n");
        }
    }

    /**
     * Updates a selected field of a match record using a popup menu.
     */
    private void updateMatch() {
        try {
            int id = Integer.parseInt(idField.getText().trim());

            if (!manager.exists(id)) {
                displayArea.setText("Match ID not found.\n");
                return;
            }

            String[] options = {
                    "agentName", "mapName", "kills", "deaths", "assists",
                    "headshotPercentage", "win", "matchDate", "notes"
            };

            String selectedField = (String) JOptionPane.showInputDialog(
                    this,
                    "Select the field to update:",
                    "Update Match",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (selectedField == null) {
                displayArea.setText("Update cancelled.\n");
                return;
            }

            String newValue = JOptionPane.showInputDialog(this, "Enter new value for " + selectedField + ":");

            if (newValue == null) {
                displayArea.setText("Update cancelled.\n");
                return;
            }

            String result = manager.updateMatch(id, selectedField, newValue.trim());
            displayArea.setText(result);

        } catch (NumberFormatException e) {
            displayArea.setText("Invalid Match ID.\n");
        }
    }

    /**
     * Deletes a match record by ID.
     */
    private void deleteMatch() {
        try {
            int id = Integer.parseInt(idField.getText().trim());

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete Match ID " + id + "?",
                    "Delete Match",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                displayArea.setText("Delete cancelled.\n");
                return;
            }

            String result = manager.removeMatch(id);
            displayArea.setText(result);

        } catch (NumberFormatException e) {
            displayArea.setText("Invalid Match ID.\n");
        }
    }

    /**
     * Generates the improvement summary and displays it.
     */
    private void generateSummary() {
        displayArea.setText(manager.generateImprovementSummary());
    }

    /**
     * Calculates KDA using the currently entered kills, deaths, and assists.
     */
    private void calculateKDA() {
        try {
            int kills = Integer.parseInt(killsField.getText().trim());
            int deaths = Integer.parseInt(deathsField.getText().trim());
            int assists = Integer.parseInt(assistsField.getText().trim());

            double kda = (deaths == 0) ? kills + assists : (double) (kills + assists) / deaths;
            displayArea.setText("Calculated KDA: " + String.format("%.2f", kda));

        } catch (NumberFormatException e) {
            displayArea.setText("Enter valid numeric values for kills, deaths, and assists first.\n");
        }
    }

    /**
     * Clears all user input fields and resets the display message.
     */
    private void clearFields() {
        idField.setText("");
        agentField.setText("");
        mapField.setText("");
        killsField.setText("");
        deathsField.setText("");
        assistsField.setText("");
        hsField.setText("");
        winField.setText("");
        dateField.setText("");
        notesField.setText("");

        displayArea.setText("Fields cleared.\n");
    }
}