import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import org.json.JSONObject;

public class WeatherApp extends JFrame {

    private JTextField cityField;
    private JButton getWeatherButton;
    private JTextArea resultArea;

    // Replace this with your actual API key
    private final String API_KEY = "YOUR_API_KEY_HERE";

    public WeatherApp() {
        setTitle("Weather App");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top panel for input
        JPanel topPanel = new JPanel();
        cityField = new JTextField(15);
        getWeatherButton = new JButton("Get Weather");
        topPanel.add(new JLabel("Enter city:"));
        topPanel.add(cityField);
        topPanel.add(getWeatherButton);

        // Text area for result
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Button click action
        getWeatherButton.addActionListener(e -> fetchWeather());

        // Center the app on screen
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void fetchWeather() {
        String city = cityField.getText().trim();
        if (city.isEmpty()) {
            resultArea.setText("Please enter a city name.");
            return;
        }

        try {
            String urlString = 
                "https://api.openweathermap.org/data/2.5/weather?q=" + 
                URLEncoder.encode(city, "UTF-8") +
                "&appid=" + API_KEY + "&units=metric";

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(
                new InputStreamReader(conn.getInputStream())
            );
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = in.readLine()) != null) {
                response.append(line);
            }

            in.close();

            JSONObject json = new JSONObject(response.toString());
            String cityName = json.getString("name");
            double temp = json.getJSONObject("main").getDouble("temp");
            String weather = json.getJSONArray("weather")
                                 .getJSONObject(0)
                                 .getString("description");

            resultArea.setText("City: " + cityName +
                              "\nTemperature: " + temp + "°C" +
                              "\nWeather: " + weather);

        } catch (Exception ex) {
            resultArea.setText("Error fetching weather:\n" + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WeatherApp());
    }
}
