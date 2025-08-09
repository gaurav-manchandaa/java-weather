package com.weather;

import com.weather.exception.WeatherException;
import com.weather.model.WeatherData;
import com.weather.service.WeatherService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * GUI-based weather application using Java Swing
 */
public class WeatherAppGUI extends JFrame {
    
    private final WeatherService weatherService;
    
    // GUI Components
    private JTextField cityInputField;
    private JButton searchButton;
    private JLabel statusLabel;
    private JPanel weatherInfoPanel;
    private JLabel cityNameLabel;
    private JLabel temperatureLabel;
    private JLabel humidityLabel;
    private JLabel windSpeedLabel;
    private JLabel conditionsLabel;
    private JLabel weatherTypeLabel;
    private JProgressBar progressBar;
    
    public WeatherAppGUI() {
        this.weatherService = new WeatherService();
        initializeGUI();
    }
    
    /**
     * Main entry point for the GUI application
     */
    public static void main(String[] args) {
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Fallback to default look and feel
        }
        
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new WeatherAppGUI().setVisible(true);
            }
        });
    }
    
    /**
     * Initializes the GUI components and layout
     */
    private void initializeGUI() {
        setupMainWindow();
        createComponents();
        layoutComponents();
        setupEventHandlers();
    }
    
    /**
     * Sets up the main window properties
     */
    private void setupMainWindow() {
        setTitle("Java Weather Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null); // Center on screen
    }
    
    /**
     * Creates all GUI components
     */
    private void createComponents() {
        // Input components
        cityInputField = new JTextField(20);
        cityInputField.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        
        searchButton = new JButton("Get Weather");
        searchButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        searchButton.setBackground(new Color(52, 152, 219));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        
        // Status and progress components
        statusLabel = new JLabel(" "); // Empty space initially
        statusLabel.setFont(new Font(Font.SANS_SERIF, Font.ITALIC, 12));
        statusLabel.setForeground(Color.GRAY);
        
        progressBar = new JProgressBar();
        progressBar.setIndeterminate(true);
        progressBar.setVisible(false);
        
        // Weather information panel
        weatherInfoPanel = new JPanel();
        weatherInfoPanel.setLayout(new GridBagLayout());
        weatherInfoPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY), 
                "Weather Information",
                0, 0, new Font(Font.SANS_SERIF, Font.BOLD, 14)));
        weatherInfoPanel.setVisible(false);
        
        // Weather data labels
        cityNameLabel = createInfoLabel("", Font.BOLD, 16);
        temperatureLabel = createInfoLabel("", Font.PLAIN, 14);
        humidityLabel = createInfoLabel("", Font.PLAIN, 14);
        windSpeedLabel = createInfoLabel("", Font.PLAIN, 14);
        conditionsLabel = createInfoLabel("", Font.PLAIN, 14);
        weatherTypeLabel = createInfoLabel("", Font.PLAIN, 14);
    }
    
    /**
     * Creates a formatted info label
     * 
     * @param text the label text
     * @param fontStyle the font style
     * @param fontSize the font size
     * @return formatted JLabel
     */
    private JLabel createInfoLabel(String text, int fontStyle, int fontSize) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(Font.SANS_SERIF, fontStyle, fontSize));
        return label;
    }
    
    /**
     * Layouts all components using appropriate layout managers
     */
    private void layoutComponents() {
        setLayout(new BorderLayout());
        
        // Top panel for input
        JPanel topPanel = createTopPanel();
        add(topPanel, BorderLayout.NORTH);
        
        // Center panel for weather information
        JPanel centerPanel = createCenterPanel();
        add(centerPanel, BorderLayout.CENTER);
        
        // Bottom panel for status
        JPanel bottomPanel = createBottomPanel();
        add(bottomPanel, BorderLayout.SOUTH);
        
        pack();
    }
    
    /**
     * Creates the top input panel
     */
    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel();
        topPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        topPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 0));
        
        JLabel instructionLabel = new JLabel("Enter city name:");
        instructionLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        
        topPanel.add(instructionLabel);
        topPanel.add(cityInputField);
        topPanel.add(searchButton);
        
        return topPanel;
    }
    
    /**
     * Creates the center weather information panel
     */
    private JPanel createCenterPanel() {
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(new EmptyBorder(0, 20, 20, 20));
        
        // Progress bar panel
        JPanel progressPanel = new JPanel();
        progressPanel.add(progressBar);
        centerPanel.add(progressPanel, BorderLayout.NORTH);
        
        // Weather info layout
        layoutWeatherInfoPanel();
        centerPanel.add(weatherInfoPanel, BorderLayout.CENTER);
        
        return centerPanel;
    }
    
    /**
     * Layouts the weather information panel
     */
    private void layoutWeatherInfoPanel() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 10, 5, 10);
        
        // City name (spans two columns)
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        weatherInfoPanel.add(cityNameLabel, gbc);
        
        // Reset for other components
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        
        // Temperature
        gbc.gridx = 0; gbc.gridy = 1;
        weatherInfoPanel.add(new JLabel("🌡️ Temperature:"), gbc);
        gbc.gridx = 1;
        weatherInfoPanel.add(temperatureLabel, gbc);
        
        // Humidity
        gbc.gridx = 0; gbc.gridy = 2;
        weatherInfoPanel.add(new JLabel("💧 Humidity:"), gbc);
        gbc.gridx = 1;
        weatherInfoPanel.add(humidityLabel, gbc);
        
        // Wind Speed
        gbc.gridx = 0; gbc.gridy = 3;
        weatherInfoPanel.add(new JLabel("💨 Wind Speed:"), gbc);
        gbc.gridx = 1;
        weatherInfoPanel.add(windSpeedLabel, gbc);
        
        // Conditions
        gbc.gridx = 0; gbc.gridy = 4;
        weatherInfoPanel.add(new JLabel("☁️ Conditions:"), gbc);
        gbc.gridx = 1;
        weatherInfoPanel.add(conditionsLabel, gbc);
        
        // Weather Type
        gbc.gridx = 0; gbc.gridy = 5;
        weatherInfoPanel.add(new JLabel("📊 Weather:"), gbc);
        gbc.gridx = 1;
        weatherInfoPanel.add(weatherTypeLabel, gbc);
    }
    
    /**
     * Creates the bottom status panel
     */
    private JPanel createBottomPanel() {
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBorder(new EmptyBorder(0, 20, 20, 20));
        bottomPanel.add(statusLabel);
        return bottomPanel;
    }
    
    /**
     * Sets up event handlers for user interactions
     */
    private void setupEventHandlers() {
        // Search button click
        searchButton.addActionListener(new SearchButtonListener());
        
        // Enter key in text field
        cityInputField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    performWeatherSearch();
                }
            }
        });
    }
    
    /**
     * Action listener for the search button
     */
    private class SearchButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            performWeatherSearch();
        }
    }
    
    /**
     * Performs weather search in a background thread
     */
    private void performWeatherSearch() {
        String cityName = cityInputField.getText().trim();
        
        if (cityName.isEmpty()) {
            showStatusMessage("Please enter a city name.", Color.RED);
            return;
        }
        
        // Disable input during search
        setInputEnabled(false);
        showProgressBar(true);
        hideWeatherInfo();
        showStatusMessage("Fetching weather data for " + cityName + "...", Color.BLUE);
        
        // Perform search in background thread
        SwingWorker<WeatherData, Void> worker = new SwingWorker<WeatherData, Void>() {
            @Override
            protected WeatherData doInBackground() throws Exception {
                return weatherService.getWeatherByCity(cityName);
            }
            
            @Override
            protected void done() {
                try {
                    WeatherData weatherData = get();
                    displayWeatherData(weatherData);
                    showStatusMessage("Weather data updated successfully.", new Color(34, 139, 34));
                } catch (Exception e) {
                    Throwable cause = e.getCause();
                    if (cause instanceof WeatherException) {
                        handleWeatherException((WeatherException) cause);
                    } else {
                        showStatusMessage("An unexpected error occurred: " + e.getMessage(), Color.RED);
                    }
                } finally {
                    setInputEnabled(true);
                    showProgressBar(false);
                }
            }
        };
        
        worker.execute();
    }
    
    /**
     * Displays weather data in the GUI
     * 
     * @param weatherData the weather data to display
     */
    private void displayWeatherData(WeatherData weatherData) {
        cityNameLabel.setText(String.format("%s, %s", weatherData.getCityName(), weatherData.getCountry()));
        temperatureLabel.setText(String.format("%.1f°C", weatherData.getTemperature()));
        humidityLabel.setText(String.format("%d%%", weatherData.getHumidity()));
        windSpeedLabel.setText(String.format("%.1f m/s", weatherData.getWindSpeed()));
        conditionsLabel.setText(capitalizeWords(weatherData.getDescription()));
        weatherTypeLabel.setText(weatherData.getMainWeather());
        
        showWeatherInfo();
    }
    
    /**
     * Handles weather exceptions and shows appropriate error messages
     * 
     * @param e the WeatherException to handle
     */
    private void handleWeatherException(WeatherException e) {
        String message = e.getMessage();
        showStatusMessage("Error: " + message, Color.RED);
        
        String lowerMessage = message.toLowerCase();
        
        if (lowerMessage.contains("city not found")) {
            JOptionPane.showMessageDialog(this,
                "City not found. Please check the spelling and try again.\n" +
                "You can also try adding the country code (e.g., 'London,UK')",
                "City Not Found", JOptionPane.WARNING_MESSAGE);
        } else if (lowerMessage.contains("api key")) {
            JOptionPane.showMessageDialog(this,
                "Setup required:\n" +
                "1. Get a free API key from https://openweathermap.org/api\n" +
                "2. Replace 'YOUR_API_KEY_HERE' in WeatherService.java with your actual API key",
                "API Key Required", JOptionPane.ERROR_MESSAGE);
        } else if (lowerMessage.contains("network")) {
            JOptionPane.showMessageDialog(this,
                "Network error: Please check your internet connection and try again.",
                "Connection Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Shows or hides the progress bar
     * 
     * @param show true to show, false to hide
     */
    private void showProgressBar(boolean show) {
        progressBar.setVisible(show);
        revalidate();
    }
    
    /**
     * Shows or hides weather information panel
     */
    private void showWeatherInfo() {
        weatherInfoPanel.setVisible(true);
        pack();
    }
    
    private void hideWeatherInfo() {
        weatherInfoPanel.setVisible(false);
        pack();
    }
    
    /**
     * Enables or disables input components
     * 
     * @param enabled true to enable, false to disable
     */
    private void setInputEnabled(boolean enabled) {
        cityInputField.setEnabled(enabled);
        searchButton.setEnabled(enabled);
    }
    
    /**
     * Shows status message with specified color
     * 
     * @param message the message to show
     * @param color the text color
     */
    private void showStatusMessage(String message, Color color) {
        statusLabel.setText(message);
        statusLabel.setForeground(color);
    }
    
    /**
     * Capitalizes each word in a string
     * 
     * @param text the text to capitalize
     * @return capitalized text
     */
    private String capitalizeWords(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        
        StringBuilder result = new StringBuilder();
        String[] words = text.split(" ");
        
        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                result.append(" ");
            }
            
            String word = words[i];
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)));
                if (word.length() > 1) {
                    result.append(word.substring(1).toLowerCase());
                }
            }
        }
        
        return result.toString();
    }
}
